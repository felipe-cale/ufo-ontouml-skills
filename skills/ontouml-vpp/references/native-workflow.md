# Operação nativa (Visual Paradigm + OntoUML Plugin)

## Descoberta de caminhos

O script `scripts/Invoke-OntoumlVpp.ps1` descobre automaticamente os caminhos padrão do ambiente quando não informados explicitamente (ou aceita parâmetros e variáveis de ambiente):

- **Visual Paradigm (`-VpHome` ou `$env:VP_HOME`):** ex. `C:/Program Files/Visual Paradigm CE 18.1` (Windows), `/Applications/Visual Paradigm.app/Contents/Resources/app` (macOS) ou `/opt/VisualParadigm` (Linux).
- **Plugin OntoUML (`-OntoumlPluginDirectory` ou `$env:VP_PLUGINS_DIR`):** busca `ontouml-vp-plugin*` em `%APPDATA%/VisualParadigm/plugins` (Windows) ou `~/.config/VisualParadigm/plugins` (Linux/macOS). Plugin oficial: ID `it.unibz.inf.ontouml.vp`.
- **JDK (`-Javac` ou `javac` no `PATH` / `$env:JAVA_HOME`):** compilador Java 11+ (compilado com `--release 11` para compatibilidade com o runtime JRE 11 embutido no VP).
- **Runtime VP:** `<VP_HOME>/jre/bin/java` (Java 11 na instalação exercitada: VP CE 18.1 + plugin 0.5.3).

Verificar `plugin.xml`, `openapi.jar`, `vpplatform.jar` e classes do plugin. Conferir processos antes de mexer em plugins; não fechar trabalho aberto do usuário. O wrapper instala apenas o adaptador `ontouml-vpp-bridge` (ID `ontouml.vpp.bridge`), separado do plugin oficial. Não recompilar o adaptador enquanto ele estiver executando.

## Compilar e executar

```powershell
$skillRoot = '<caminho-para-skills/ontouml-vpp>'

# 1. Compilar e instalar o adaptador (VpHome e Javac podem ser autodetectados ou passados explicitamente)
& "$skillRoot/scripts/Invoke-OntoumlVpp.ps1" -Action compile `
  -VpHome '<VP_HOME>'

# 2. Construir novo VPP a partir de JSON (usa assets/empty-project.vpp por padrão; não abre a GUI)
& "$skillRoot/scripts/Invoke-OntoumlVpp.ps1" -Action build `
  -VpHome '<VP_HOME>' `
  -ModelPath "$skillRoot/assets/minimal-project.json" `
  -TargetVpp '<caminho-saida>/modelo.vpp' `
  -OutputDirectory '<caminho-saida>/qa-build'

# 3. Outro processo reabre o arquivo efetivamente salvo para auditoria e exportação
& "$skillRoot/scripts/Invoke-OntoumlVpp.ps1" -Action inspect `
  -VpHome '<VP_HOME>' `
  -ProjectPath '<caminho-saida>/modelo.vpp' `
  -OutputDirectory '<caminho-saida>/qa-reopen'
```

Substituir caminhos por entradas reais. Para uma base vazia alternativa, acrescentar `-ProjectPath '<caminho>/vazio.vpp'`. `inspect` sempre exige o caminho do projeto. QA exige pasta ainda inexistente e build recusa sobrescrever VPP, evitando aceitar relatórios antigos como sucesso novo. Para uma revisão, preservar a versão anterior ou usar outro destino conforme o pedido.

O host abre `session-input.vpp`, uma cópia. O adaptador recebe um caminho de configuração JSON em `-pluginargs`. O wrapper compara o hash da entrada original antes/depois. `-UpgradeProject`, quando necessário para versão antiga, afeta a cópia.

Na instalação CE18.1 examinada em 20/11/2026, o host `Plugin` anuncia `-upgrade-project`, mas não chama previamente o conversor usado por outros comandos. O wrapper atualizado executa primeiro o comando nativo `ExportDiagramImage` com essa opção e um nome de diagrama de sondagem, sobre `session-input.vpp`, e depois abre a cópia pelo host `Plugin`. O log de conversão e o backup do fornecedor permanecem no QA. Um aviso de versão antiga seguido de inventário vazio deve interromper o fluxo; não equivale a inspeção válida. O comportamento foi conferido com uma referência antiga fornecida pelo usuário, sem importar seu domínio para outro projeto. Revalidar esse caminho em outras versões.

## Por que chamar Java diretamente

A documentação descreve `Plugin.bat -project ... -pluginid ... -pluginargs ...`. O script legado da instalação exercitada contém `-XX:MaxPermSize=256m`, incompatível com Java 11, e presume diretórios relativos. O wrapper usa o mesmo host `com.vp.cmd.Plugin`, runtime do VP, diretório `<VP>/bin` e classpath `<VP>/lib/*;<VP>/ormlib/*;<diretório-plugin-ontouml>`, sem essa opção obsoleta. Incluir o diretório OntoUML no classpath de execução também: plugins separados não necessariamente compartilham classloaders. Não modificar scripts do fornecedor.

Compilar com `javac --release 11` nessa configuração. Em outra instalação, verificar a versão do runtime antes de ajustar bytecode/API.

## Diagnóstico

- Plugin não encontrado: verificar ID, diretório efetivo e log.
- ClassNotFound/NoSuchMethod: conferir versões/classpath; consultar `javap` ou fontes da versão instalada.
- Execução bloqueada: ler log e examinar processo. `newProject()` pode abrir confirmação porque o plugin cria estereótipos; por isso usar projeto vazio descartável. Não matar processos de outras tarefas.
- Estereótipo invisível: conferir `hasStereotype`, IDs ocultos e ícones. Aparência e semântica são verificações distintas.
- Classes com cor padrão azul apesar de estereótipos corretos: seguir [appearance.md](appearance.md). O modo `style` usa a pintura oficial e a marca de diagrama em cópia, sem reconstruir o domínio.
- Nomes repetidos: usar IDs ou caminhos de pacote, não nome curto como chave única.
- Arrays da API podem ser `null` quando não há elementos, inclusive estereótipos de atributos/pontas; normalizar para coleção vazia ao inventariar.
- O loader de diagramas 0.5.3 pode registrar um aviso `expected: IAssociationClass; actual: Association` após já criar a associação normal. Conferir views e imagem antes de concluir falha ou criar conector duplicado.
- Sem projeto vazio: usar primeiro `assets/empty-project.vpp`. Se ausente ou incompatível, consultar o contexto anterior indicado pelo usuário e localizar uma base nativa; inspecionar em cópia e conferir ausência de classes, relações, conjuntos, instâncias e diagramas de domínio. Uma base antiga pode exigir `-UpgradeProject`, aplicado somente à cópia. Não limpar o projeto ativo do usuário nem usar um modelo de outro domínio sem conferir seu conteúdo. Só recorrer à interface se não houver caminho adequado pela API, explicando previamente o motivo.

## Base vazia incluída

`assets/empty-project.vpp` foi criada nativamente no VP CE 18.1 (build 20260905) e reaberta pela API Java com o plugin OntoUML 0.5.3. Não contém elementos nem diagramas de domínio. Estereótipos e configurações técnicos do VP/plugin podem estar presentes. Não editar internamente o arquivo: o wrapper preserva seu hash e importa em uma cópia descartável. A compatibilidade com outras versões deve ser conferida por inspeção nativa.

## Fontes primárias

- [VP — executar plugins sem interface](https://www.visual-paradigm.com/support/documents/vpuserguide/124/255/84449_runningplug-.html).
- [VP — Open API](https://circle.visual-paradigm.com/docs/open-api/).
- [Plugin OntoUML — código e releases](https://github.com/OntoUML/ontouml-vp-plugin).

Essas fontes documentam host/plugin. Reparos de importação são observações locais, não garantias universais do fornecedor.

## Teste de funcionamento realizado

Em 2 nov. 2026, o exemplo fictício incluído foi compilado, importado, salvo e reaberto em outro processo. Foram comparadas duas classes com estereótipo real `kind`, um atributo tipado/documentado, uma associação com tipos de ponta e multiplicidades, e um diagrama com três views. As imagens foram inspecionadas, os hashes das entradas permaneceram iguais e o export reaberto recebeu zero achados estruturais do serviço público indicado na referência de validação. Isso exercita o fluxo básico; não constitui teste de todas as construções/metapropriedades suportadas pelo plugin.
