# Skills de Agentes para UFO e OntoUML (`guizzardi-ufo` + `ontouml-vpp`)

[![DOI](https://zenodo.org/badge/DOI/10.5281/zenodo.25364235.svg)](https://doi.org/10.5281/zenodo.25364235)
[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

**Português** | [English](README.md)

Este repositório apresenta duas [Agent Skills](https://agentskills.io/) **criadas por Felipe Calé como produção acadêmica do trabalho final da disciplina de Engenharia de Ontologias**, ministrada pela **Profa. Maria Luiza Machado Campos** no Programa de Pós-Graduação em Informática (**PPGI / Instituto de Computação — Universidade Federal do Rio de Janeiro, UFRJ**).

A criação articula **fundamentação ontológica e automação de ferramentas** para apoiar a análise, a construção e a revisão de modelos conceituais. A skill **`guizzardi-ufo`** reúne protocolos de análise baseados na **Unified Foundational Ontology (UFO-A, UFO-B e UFO-C)**, em **OntoUML 2.0**, **MLT**, **M-OPL** e **gUFO**. A skill **`ontouml-vpp`** reúne procedimentos e scripts para criar, inspecionar e verificar projetos nativos do **Visual Paradigm (`.vpp`)**, com execução sem interface gráfica e integração ao plugin oficial OntoUML.

Desenvolvidas e aplicadas na evolução ontológica do modelo de referência do diário glicêmico [MyGlico](https://github.com/felipe-cale/myglico), as duas skills organizam o conhecimento e os procedimentos produzidos nesse trabalho em recursos reutilizáveis por agentes de IA compatíveis com o padrão `SKILL.md`.

## Contribuição acadêmica

A contribuição deste trabalho consiste na criação das skills, de seus protocolos de análise, referências organizadas e recursos de automação, articulando a literatura de engenharia de ontologias à prática de modelagem assistida por agentes de IA. As teorias, linguagens e ferramentas utilizadas constituem a base conceitual e técnica dessa criação, com seus respectivos créditos preservados.

As skills cumprem funções complementares: `guizzardi-ufo` apoia a justificativa das decisões conceituais; `ontouml-vpp` apoia sua materialização e conferência no Visual Paradigm. A verificação estrutural oferece evidências sobre o modelo, enquanto a adequação ontológica exige análise fundamentada do domínio.

---

## Skills Incluídas

| Skill | Diretório | Finalidade |
| :--- | :--- | :--- |
| **`guizzardi-ufo`** | [`skills/guizzardi-ufo`](skills/guizzardi-ufo/SKILL.md) | Análise, fundamentação e revisão ontológica em UFO-A/B/C, OntoUML 2.0, MLT, M-OPL e gUFO — com testes diagnósticos, catálogo de antipadrões e protocolo de rastreabilidade. *(Persona acadêmica de estudo inspirada na obra publicada de Giancarlo Guizzardi e do grupo NEMO/OntoUML; não implica contato nem endosso do pesquisador real.)* |
| **`ontouml-vpp`** | [`skills/ontouml-vpp`](skills/ontouml-vpp/SKILL.md) | Criação, inspeção, Smart Coloring oficial, exportação JSON e conferência pós-reabertura de arquivos `.vpp` nativos do Visual Paradigm via plugin oficial OntoUML (`com.vp.cmd.Plugin`), além de verificação estrutural no `OntoUML Server` (`/v1/verify`). |

---

## Estrutura do Repositório

```text
.
├── README.md                                  # Documentação em inglês (padrão)
├── README.pt-br.md                            # Documentação em português
├── CITATION.cff                               # Metadados de citação (CFF 1.2.0)
├── .zenodo.json                               # Metadados para arquivamento no Zenodo
├── LICENSE                                    # Licença Apache 2.0
└── skills/
    ├── guizzardi-ufo/
    │   ├── SKILL.md                           # Protocolo principal de revisão ontológica
    │   └── references/
    │       ├── ufo-ontouml2-taxonomy.md       # Taxonomia UFO-A / OntoUML 2.0 e regras formais (K1–K4 etc.)
    │       ├── part-whole-ufob-ufoc-opl.md    # Parte-todo, UFO-B (eventos/situações), UFO-C e OPL/M-OPL
    │       └── diagnostic-tests-and-antipatterns.md # Testes diagnósticos, antipadrões e fronteira gUFO/OWL
    └── ontouml-vpp/
        ├── SKILL.md                           # Fluxo nativo Visual Paradigm + Plugin OntoUML
        ├── assets/
        │   ├── empty-project.vpp              # Projeto VPP nativo vazio de referência
        │   └── minimal-project.json           # Exemplo técnico mínimo para teste
        ├── references/
        │   ├── native-workflow.md             # Guia da API Java headless e autodescoberta
        │   ├── json-and-api.md                # Esquema JSON OntoUML e notas da VP Open API
        │   ├── appearance.md                  # Smart Coloring oficial e marca de diagrama OntoUML
        │   └── validation.md                  # Persistência, verificação estrutural e limites
        └── scripts/
            ├── Invoke-OntoumlVpp.ps1          # Wrapper PowerShell portátil (autodetecta VP/JDK)
            ├── OntoumlVppBridge.java          # Adaptador genérico de plugin VP (ontouml.vpp.bridge)
            └── verify_ontouml.mjs             # Cliente de verificação estrutural para o OntoUML Server
```

---

## Instalação (Qualquer Agente de IA)

Ambas as skills seguem o padrão aberto `SKILL.md`, sem dependências específicas de Codex ou Antigravity e sem caminhos fixos de máquina.

### Opção 1 — CLI Universal (`npx skills`)

Instala ambas as skills automaticamente em Claude Code, OpenAI Codex, Google Antigravity, Cursor, Gemini CLI, OpenCode, Windsurf, Cline, GitHub Copilot e outros agentes compatíveis:

```bash
npx skills add felipe-cale/ufo-ontouml-skills
```

Para instalar apenas uma skill:

```bash
npx skills add felipe-cale/ufo-ontouml-skills --skill guizzardi-ufo
npx skills add felipe-cale/ufo-ontouml-skills --skill ontouml-vpp
```

### Opção 2 — Instalação Manual (Cópia para o Diretório de Skills do Agente)

Clone o repositório e copie `skills/guizzardi-ufo` e `skills/ontouml-vpp` para a pasta de skills do seu agente:

```bash
git clone https://github.com/felipe-cale/ufo-ontouml-skills.git
```

Diretórios globais mais comuns:

| Agente / Ferramenta de IA | Diretório Global de Skills |
| :--- | :--- |
| **Universal / Agent Skills** | `~/.agents/skills/` |
| **Claude Code** | `~/.claude/skills/` |
| **OpenAI Codex** | `~/.codex/skills/` |
| **Google Antigravity** | `~/.gemini/config/skills/` |
| **Cursor** | `~/.cursor/skills/` (ou `.cursor/skills/` no workspace) |
| **Gemini CLI** | `~/.gemini/skills/` |

---

## Pré-requisitos para `ontouml-vpp` (Opcionais para `guizzardi-ufo`)

A skill `guizzardi-ufo` funciona imediatamente sem nenhuma dependência de software externo.

Para executar fluxos nativos de criação/inspeção de `.vpp` com a `ontouml-vpp`, são necessários:

1. **Visual Paradigm** (exercitado com Visual Paradigm CE 18.1).
2. **Plugin oficial OntoUML para Visual Paradigm** (`ontouml-vp-plugin`, exercitado na v0.5.3 — [OntoUML/ontouml-vp-plugin](https://github.com/OntoUML/ontouml-vp-plugin)).
3. **JDK 11+** (`javac`) para compilar o adaptador Java local uma única vez (`--release 11`).
4. **Node.js 18+** (opcional) para executar `scripts/verify_ontouml.mjs` contra um endpoint do OntoUML Server (ex.: `http://api.ontouml.org/v1/verify`).

### Autodescoberta e Primeira Compilação

O script `Invoke-OntoumlVpp.ps1` detecta automaticamente o Visual Paradigm, o `javac` e a pasta do plugin OntoUML quando disponíveis, ou aceita parâmetros explícitos / variáveis de ambiente (`VP_HOME`, `VP_PLUGINS_DIR`, `JAVA_HOME`):

```powershell
# Compilar e instalar o adaptador Java neutro (ontouml.vpp.bridge)
./skills/ontouml-vpp/scripts/Invoke-OntoumlVpp.ps1 -Action compile

# Inspecionar um arquivo .vpp existente em cópia segura (com verificação de hash)
./skills/ontouml-vpp/scripts/Invoke-OntoumlVpp.ps1 `
  -Action inspect `
  -ProjectPath ./caminho/para/modelo.vpp `
  -OutputDirectory ./qa-inspect

# Executar verificação estrutural no JSON exportado após reabertura
node ./skills/ontouml-vpp/scripts/verify_ontouml.mjs `
  --input ./qa-inspect/native-export.json `
  --output ./qa-inspect/structural-verification.json `
  --endpoint http://api.ontouml.org/v1/verify
```

---

## Como Citar

Se utilizar estas skills em trabalhos acadêmicos ou projetos de modelagem conceitual, cite este repositório (ver [`CITATION.cff`](CITATION.cff)):

```bibtex
@software{cale2026ufo_ontouml_skills,
  author       = {Cal{\'e}, Felipe},
  title        = {UFO \& OntoUML Agent Skills: Portable Conceptual Modeling Review and Native Visual Paradigm Automation},
  year         = {2026},
  version      = {1.0.1},
  publisher    = {Zenodo},
  doi          = {10.5281/zenodo.25364235},
  url          = {https://doi.org/10.5281/zenodo.25364235},
  note         = {Concept DOI: 10.5281/zenodo.25364235. Desenvolvido na disciplina de Engenharia de Ontologias (Profa. Maria Luiza Machado Campos), PPGI/UFRJ}
}
```

## Licença

Distribuído sob a [Licença Apache 2.0](LICENSE).
