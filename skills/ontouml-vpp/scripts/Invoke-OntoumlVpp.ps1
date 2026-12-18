[CmdletBinding()]
param(
    [Parameter(Mandatory)][ValidateSet('compile','build','inspect','style')][string]$Action,
    [string]$VpHome,
    [string]$OntoumlPluginDirectory,
    [string]$Javac,
    [string]$ProjectPath,
    [string]$ModelPath,
    [string]$TargetVpp,
    [string]$OutputDirectory,
    [switch]$UpgradeProject
)
$ErrorActionPreference = 'Stop'

# Auto-discover Visual Paradigm installation if -VpHome is not supplied
if (-not $VpHome) {
    if ($env:VP_HOME -and (Test-Path -LiteralPath $env:VP_HOME)) {
        $VpHome = $env:VP_HOME
    } else {
        $vpCandidates = @(
            'C:/Program Files/Visual Paradigm*',
            'D:/Visual Paradigm*',
            '/Applications/Visual Paradigm*.app/Contents/Resources/app',
            '/opt/VisualParadigm*'
        ) | ForEach-Object { Get-Item -Path $_ -ErrorAction SilentlyContinue } | Sort-Object FullName -Descending
        if ($vpCandidates.Count -ge 1) {
            $VpHome = $vpCandidates[0].FullName
        } else {
            throw 'Visual Paradigm directory not found. Pass -VpHome <path> or set the VP_HOME environment variable.'
        }
    }
}
$vpRoot = (Resolve-Path -LiteralPath $VpHome).Path

# Auto-discover Visual Paradigm plugins root (Windows / Linux / macOS)
$vpPluginsRoot = if ($env:VP_PLUGINS_DIR) {
    $env:VP_PLUGINS_DIR
} elseif ($env:APPDATA) {
    Join-Path $env:APPDATA 'VisualParadigm/plugins'
} elseif ($env:HOME) {
    Join-Path $env:HOME '.config/VisualParadigm/plugins'
} else {
    throw 'Cannot determine Visual Paradigm plugins directory. Set VP_PLUGINS_DIR or pass -OntoumlPluginDirectory.'
}

if (-not $OntoumlPluginDirectory) {
    $pluginCandidates = @(Get-ChildItem -LiteralPath $vpPluginsRoot -Directory -ErrorAction SilentlyContinue |
        Where-Object { $_.Name -like 'ontouml-vp-plugin*' } | Sort-Object Name -Descending)
    if ($pluginCandidates.Count -ne 1) { throw "Pass -OntoumlPluginDirectory explicitly: expected one installed ontouml-vp-plugin* in $vpPluginsRoot." }
    $OntoumlPluginDirectory = $pluginCandidates[0].FullName
}
$ontoRoot = (Resolve-Path -LiteralPath $OntoumlPluginDirectory).Path
if (-not (Test-Path -LiteralPath (Join-Path $ontoRoot 'plugin.xml'))) { throw 'Missing plugin.xml in OntoUML plugin directory.' }

$bridgeRoot = Join-Path $vpPluginsRoot 'ontouml-vpp-bridge'
$bridgeClass = Join-Path $bridgeRoot 'ontouml/vpp/bridge/OntoumlVppBridge.class'

if ($Action -eq 'compile') {
    if (-not $Javac) {
        $cmd = Get-Command javac -ErrorAction SilentlyContinue
        if ($cmd) {
            $Javac = $cmd.Source
        } elseif ($env:JAVA_HOME -and (Test-Path -LiteralPath (Join-Path $env:JAVA_HOME 'bin/javac.exe'))) {
            $Javac = Join-Path $env:JAVA_HOME 'bin/javac.exe'
        } elseif ($env:JAVA_HOME -and (Test-Path -LiteralPath (Join-Path $env:JAVA_HOME 'bin/javac'))) {
            $Javac = Join-Path $env:JAVA_HOME 'bin/javac'
        } else {
            $jdkCand = @(Get-Item -Path 'C:/Program Files/Java/jdk*/bin/javac.exe' -ErrorAction SilentlyContinue | Sort-Object FullName -Descending)
            if ($jdkCand.Count -ge 1) { $Javac = $jdkCand[0].FullName }
            else { throw 'javac not found. Pass -Javac <path> or ensure JDK 11+ is on PATH / JAVA_HOME.' }
        }
    }
    New-Item -ItemType Directory -Path $bridgeRoot -Force | Out-Null
    $cpSep = [IO.Path]::PathSeparator
    $compileCp = "$vpRoot/lib/*$cpSep$vpRoot/ormlib/*$cpSep$ontoRoot"
    & $Javac --release 11 -encoding UTF-8 -cp $compileCp -d $bridgeRoot (Join-Path $PSScriptRoot 'OntoumlVppBridge.java')
    if ($LASTEXITCODE -ne 0) { throw "Compilation failed: $LASTEXITCODE" }
    $utf8NoBom = New-Object System.Text.UTF8Encoding $false
    [IO.File]::WriteAllText((Join-Path $bridgeRoot 'plugin.xml'), '<plugin id="ontouml.vpp.bridge" name="OntoUML VPP Bridge" description="Generic native build and inspection bridge for OntoUML/Visual Paradigm" provider="Local" class="ontouml.vpp.bridge.OntoumlVppBridge"/>', $utf8NoBom)
    Write-Output "Compiled bridge: $bridgeRoot"
    return
}
if (-not (Test-Path -LiteralPath $bridgeClass)) { throw 'Run -Action compile first.' }
if (-not $OutputDirectory) { throw 'OutputDirectory required.' }
if (-not $ProjectPath) {
    if ($Action -ne 'build') { throw 'ProjectPath required for inspect.' }
    $ProjectPath = Join-Path $PSScriptRoot '../assets/empty-project.vpp'
    if (-not (Test-Path -LiteralPath $ProjectPath)) {
        throw 'Bundled empty VPP is missing. Inspect a candidate empty native VPP and pass -ProjectPath; do not assume UI control is required.'
    }
}
$inputVpp = (Resolve-Path -LiteralPath $ProjectPath).Path
$qaRoot = [IO.Path]::GetFullPath($OutputDirectory)
if (Test-Path -LiteralPath $qaRoot) { throw 'OutputDirectory must not exist; use a fresh QA directory.' }
if ($Action -in @('build','style')) {
    if (-not $TargetVpp) { throw 'TargetVpp required.' }
    if ($Action -eq 'build') {
        if (-not $ModelPath) { throw 'ModelPath required for build.' }
        $ModelPath = (Resolve-Path -LiteralPath $ModelPath).Path
    }
    $TargetVpp = [IO.Path]::GetFullPath($TargetVpp)
    if (Test-Path -LiteralPath $TargetVpp) { throw 'Refusing to overwrite TargetVpp.' }
}
New-Item -ItemType Directory -Path $qaRoot | Out-Null
$beforeHash = (Get-FileHash -LiteralPath $inputVpp -Algorithm SHA256).Hash
$sessionVpp = Join-Path $qaRoot 'session-input.vpp'
Copy-Item -LiteralPath $inputVpp -Destination $sessionVpp
$configPath = Join-Path $qaRoot 'bridge-config.json'
$utf8NoBom = New-Object System.Text.UTF8Encoding $false
$cfgJson = @{action=$Action;outputDirectory=$qaRoot;modelPath=$ModelPath;targetVpp=$TargetVpp} | ConvertTo-Json
[IO.File]::WriteAllText($configPath, $cfgJson, $utf8NoBom)
$cpSep = [IO.Path]::PathSeparator
$java = if (Test-Path -LiteralPath (Join-Path $vpRoot 'jre/bin/java.exe')) { Join-Path $vpRoot 'jre/bin/java.exe' } else { Join-Path $vpRoot 'jre/bin/java' }
$javaArgs = @('-Xms256m','-Xmx1024m','-Djava.awt.headless=true','-cp',".$cpSep$vpRoot/lib/*$cpSep$vpRoot/ormlib/*$cpSep$ontoRoot",'com.vp.cmd.Plugin','-project',$sessionVpp)
if ($UpgradeProject) { $javaArgs += '-upgrade-project' }
$javaArgs += @('-pluginid','ontouml.vpp.bridge','-pluginargs',$configPath)
$logPath = Join-Path $qaRoot 'native-run.log'
try {
    Push-Location -LiteralPath (Join-Path $vpRoot 'bin')
    if ($UpgradeProject) {
        # Plugin advertises -upgrade-project but does not run the converter in this build.
        # ExportDiagramImage invokes the vendor converter first, solely on our session copy.
        $conversionLog=Join-Path $qaRoot 'native-conversion.log'
        $ErrorActionPreference = 'Continue'
        & $java '-Xmx1024m' '-Djava.awt.headless=true' '-cp' ".;$vpRoot/lib/*;$vpRoot/ormlib/*" 'com.vp.cmd.ExportDiagramImage' '-project' $sessionVpp '-upgrade-project' '-out' (Join-Path $qaRoot 'conversion-probe') '-diagram' '__ontouml_conversion_probe__' '-type' 'png' *> $conversionLog
        $convExit = $LASTEXITCODE
        $ErrorActionPreference = 'Stop'
        if ($convExit -ne 0) { throw "Native conversion failed; inspect $conversionLog" }
    }
    $ErrorActionPreference = 'Continue'
    & $java @javaArgs *> $logPath
    $nativeExit = $LASTEXITCODE
    $ErrorActionPreference = 'Stop'
} finally {
    Pop-Location
    $afterHash = (Get-FileHash -LiteralPath $inputVpp -Algorithm SHA256).Hash
    $presJson = @{input=$inputVpp;sha256Before=$beforeHash;sha256After=$afterHash;unchanged=($beforeHash -eq $afterHash)} | ConvertTo-Json
    [IO.File]::WriteAllText((Join-Path $qaRoot 'input-preservation.json'), $presJson, $utf8NoBom)
}
if ($beforeHash -ne $afterHash) { throw 'Original input hash changed.' }
if ($nativeExit -ne 0) { throw "Native host failed ($nativeExit); inspect $logPath" }
if (Select-String -LiteralPath $logPath -SimpleMatch 'Please run the script again with "-upgrade-project"' -Quiet) {
    throw 'Native project did not load: version conversion required. Empty inventory is not a successful inspection. Use -UpgradeProject on a new QA copy.'
}
if (-not (Select-String -LiteralPath $logPath -SimpleMatch "ONTOUML_VPP_OK $Action" -Quiet)) { throw "Bridge did not finish; inspect $logPath" }
foreach ($required in @('native-audit.json','native-export.json')) {
    if (-not (Test-Path -LiteralPath (Join-Path $qaRoot $required))) { throw "Missing $required" }
}
if ($Action -in @('build','style') -and -not (Test-Path -LiteralPath $TargetVpp)) { throw 'Target VPP not saved.' }
Write-Output "Native $Action completed: $qaRoot"
