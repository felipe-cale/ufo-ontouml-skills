# UFO & OntoUML Agent Skills (`guizzardi-ufo` + `ontouml-vpp`)

[![DOI](https://zenodo.org/badge/DOI/10.5281/zenodo.25364235.svg)](https://doi.org/10.5281/zenodo.25364235)
[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

[Português](README.pt-br.md) | **English**

This repository presents two [Agent Skills](https://agentskills.io/) **created by Felipe Calé as an academic contribution for the final project of the Ontology Engineering (*Engenharia de Ontologias*) course**, taught by **Prof. Maria Luiza Machado Campos** at the Graduate Program in Informatics (**PPGI / Instituto de Computação — Universidade Federal do Rio de Janeiro, UFRJ**).

The work brings together **ontological grounding and tool automation** to support the analysis, construction, and review of conceptual models. **`guizzardi-ufo`** provides analysis protocols grounded in the **Unified Foundational Ontology (UFO-A, UFO-B, and UFO-C)**, **OntoUML 2.0**, **MLT**, **M-OPL**, and **gUFO**. **`ontouml-vpp`** provides procedures and scripts for creating, inspecting, and verifying native **Visual Paradigm (`.vpp`)** projects through headless execution and integration with the official OntoUML plugin.

Developed and applied during the ontological evolution of the [MyGlico](https://github.com/felipe-cale/myglico) glycemic diary reference model, these skills organize the knowledge and procedures produced in the project into reusable resources for AI agents that support the `SKILL.md` standard.

## Academic Contribution

The contribution consists of the creation of the skills, their analysis protocols, organized references, and automation resources, connecting ontology engineering literature with AI-assisted modeling practice. The underlying theories, languages, and tools provide the conceptual and technical foundations of this work and retain their respective attribution.

The skills serve complementary purposes: `guizzardi-ufo` supports the justification of conceptual decisions; `ontouml-vpp` supports their implementation and inspection in Visual Paradigm. Structural verification provides evidence about the model, while ontological adequacy requires a grounded analysis of the domain.

---

## Included Skills

| Skill | Directory | Purpose |
| :--- | :--- | :--- |
| **`guizzardi-ufo`** | [`skills/guizzardi-ufo`](skills/guizzardi-ufo/SKILL.md) | Ontological analysis, grounding, and review in UFO-A/B/C, OntoUML 2.0, MLT, M-OPL, and gUFO — with diagnostic tests, anti-pattern catalog, and traceable audit protocols. *(Academic study persona inspired by Giancarlo Guizzardi's and NEMO/OntoUML's published work; does not imply contact with or endorsement by the researcher.)* |
| **`ontouml-vpp`** | [`skills/ontouml-vpp`](skills/ontouml-vpp/SKILL.md) | Native headless creation, inspection, Smart Coloring, JSON export, and reopen verification of Visual Paradigm `.vpp` projects via the official OntoUML VP Plugin (`com.vp.cmd.Plugin`), plus structural verification against `OntoUML Server` (`/v1/verify`). |

---

## Repository Structure

```text
.
├── README.md                                  # English documentation (default)
├── README.pt-br.md                            # Portuguese documentation
├── CITATION.cff                               # Citation metadata (CFF 1.2.0)
├── .zenodo.json                               # Zenodo archiving metadata
├── LICENSE                                    # Apache License 2.0
└── skills/
    ├── guizzardi-ufo/
    │   ├── SKILL.md                           # Main ontological review protocol
    │   └── references/
    │       ├── ufo-ontouml2-taxonomy.md       # UFO-A / OntoUML 2.0 taxonomy & formal rules (K1–K4, etc.)
    │       ├── part-whole-ufob-ufoc-opl.md    # Part-whole, UFO-B events/situations, UFO-C, OPL/M-OPL
    │       └── diagnostic-tests-and-antipatterns.md # Diagnostic tests, anti-patterns, gUFO/OWL boundary
    └── ontouml-vpp/
        ├── SKILL.md                           # Native Visual Paradigm + OntoUML plugin workflow
        ├── assets/
        │   ├── empty-project.vpp              # Clean native VP base project
        │   └── minimal-project.json           # Minimal technical test fixture
        ├── references/
        │   ├── native-workflow.md             # Headless Java API & auto-discovery guide
        │   ├── json-and-api.md                # OntoUML JSON schema & VP Open API notes
        │   ├── appearance.md                  # Official Smart Coloring & diagram markers
        │   └── validation.md                  # Persistence, structural verification & limits
        └── scripts/
            ├── Invoke-OntoumlVpp.ps1          # Cross-platform PowerShell wrapper (auto-discovers VP/JDK)
            ├── OntoumlVppBridge.java          # Generic VP plugin bridge (ontouml.vpp.bridge)
            └── verify_ontouml.mjs             # Structural verifier client for OntoUML Server
```

---

## Installation (Any AI Coding Agent)

Both skills follow the open `SKILL.md` standard and contain **no agent-specific dependencies or hardcoded machine paths**.

### Option 1 — Universal CLI (`npx skills`)

Install both skills automatically into Claude Code, OpenAI Codex, Google Antigravity, Cursor, Gemini CLI, OpenCode, Windsurf, Cline, GitHub Copilot, and other compatible agents:

```bash
npx skills add felipe-cale/ufo-ontouml-skills
```

To install a single skill:

```bash
npx skills add felipe-cale/ufo-ontouml-skills --skill guizzardi-ufo
npx skills add felipe-cale/ufo-ontouml-skills --skill ontouml-vpp
```

### Option 2 — Manual Installation (Copy into Your Agent's Skills Directory)

Clone the repository and copy `skills/guizzardi-ufo` and `skills/ontouml-vpp` into the skills folder used by your AI tool:

```bash
git clone https://github.com/felipe-cale/ufo-ontouml-skills.git
```

Common global skill directories:

| AI Agent / Tool | Global Skills Directory |
| :--- | :--- |
| **Universal / Agent Skills** | `~/.agents/skills/` |
| **Claude Code** | `~/.claude/skills/` |
| **OpenAI Codex** | `~/.codex/skills/` |
| **Google Antigravity** | `~/.gemini/config/skills/` |
| **Cursor** | `~/.cursor/skills/` (or `.cursor/skills/` in workspace) |
| **Gemini CLI** | `~/.gemini/skills/` |

---

## Prerequisites for `ontouml-vpp` (Optional for `guizzardi-ufo`)

`guizzardi-ufo` works immediately with zero external software dependencies.

To execute native `.vpp` build/inspect workflows with `ontouml-vpp`, you need:

1. **Visual Paradigm** (tested with Visual Paradigm CE 18.1).
2. **Official OntoUML Plugin for Visual Paradigm** (`ontouml-vp-plugin`, tested with v0.5.3 — [OntoUML/ontouml-vp-plugin](https://github.com/OntoUML/ontouml-vp-plugin)).
3. **JDK 11+** (`javac`) to compile the local Java bridge once (`--release 11`).
4. **Node.js 18+** (optional) to run `scripts/verify_ontouml.mjs` against an OntoUML Server endpoint (e.g., `http://api.ontouml.org/v1/verify`).

### Environment Discovery & First Compile

`Invoke-OntoumlVpp.ps1` automatically discovers Visual Paradigm, `javac`, and the OntoUML plugin directory when available, or accepts explicit parameters / environment variables (`VP_HOME`, `VP_PLUGINS_DIR`, `JAVA_HOME`):

```powershell
# Compile and install the neutral Java bridge (ontouml.vpp.bridge)
./skills/ontouml-vpp/scripts/Invoke-OntoumlVpp.ps1 -Action compile

# Inspect an existing .vpp project safely on a copy (hash-verified)
./skills/ontouml-vpp/scripts/Invoke-OntoumlVpp.ps1 `
  -Action inspect `
  -ProjectPath ./path/to/model.vpp `
  -OutputDirectory ./qa-inspect

# Run structural verification on the reopened JSON export
node ./skills/ontouml-vpp/scripts/verify_ontouml.mjs `
  --input ./qa-inspect/native-export.json `
  --output ./qa-inspect/structural-verification.json `
  --endpoint http://api.ontouml.org/v1/verify
```

---

## Citation

If you use these skills in academic work or conceptual modeling projects, please cite this repository (see [`CITATION.cff`](CITATION.cff)):

```bibtex
@software{cale2026ufo_ontouml_skills,
  author       = {Cal{\'e}, Felipe},
  title        = {UFO \& OntoUML Agent Skills: Portable Conceptual Modeling Review and Native Visual Paradigm Automation},
  year         = {2026},
  version      = {1.0.1},
  publisher    = {Zenodo},
  doi          = {10.5281/zenodo.25364235},
  url          = {https://doi.org/10.5281/zenodo.25364235},
  note         = {Concept DOI: 10.5281/zenodo.25364235. Developed for the Ontology Engineering course (Prof. Maria Luiza Machado Campos), PPGI/UFRJ}
}
```

## License

Licensed under the [Apache License 2.0](LICENSE).
