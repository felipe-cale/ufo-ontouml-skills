# Parte-Todo, UFO-B (Eventos), UFO-C (Social) e OPL/M-OPL

Referência aprofundada consolidada com base em Guizzardi (2005, Cap. 5),
Guizzardi et al. (2013, 2019, 2021/2022), Almeida, Falbo & Guizzardi (2019),
Barcellos, Falbo & Frauches (2014 — M-OPL) e Borges et al. (2026).

---

## 1. Relações Parte-Todo (Meronímia e Teoria do Todo)

### 1.1 Propriedades Primárias (Mereologia) vs. Secundárias (Teoria do Todo)

- **Primárias (ordem parcial estrita — parte própria `<`):** irreflexiva
  (`¬(x < x)`), assimétrica (`x < y → ¬(y < x)`), transitiva (`x < y ∧ y < z →
  x < z`) e suplementação fraca.
- **Problema da transitividade (WCH — Winston, Chaffin & Herrmann, 1987):** a
  transitividade vale **dentro do mesmo tipo de relação parte-todo** (e no mesmo
  contexto funcional), mas **falha em composições mistas**!
  - *Exemplo válido:* mão `componentOf` braço ∧ braço `componentOf` pessoa ⇒ mão
    `componentOf` pessoa.
  - *Contraexemplo (mista):* mão `componentOf` pessoa ∧ pessoa `memberOf` grupo
    ⇏ mão é parte do grupo.
- **Todo Integral vs. Mera Soma Extensional:** um Todo Integral exige uma
  **condição unificadora** (relação de ligação `R` entre partes) e mantém sua
  identidade mesmo trocando partes não essenciais. Já **indivíduos
  extensionais** (ex.: quantidades/massas) têm todas as partes essenciais.

### 1.2 As 5 Propriedades Secundárias em UFO-A

Distinguir rigorosamente **dependência específica (existencial)** de
**dependência genérica (por tipo)**:

| Propriedade | Direção | Tipo de dependência | Definição e Exemplo |
| :--- | :--- | :--- | :--- |
| **Parte Essencial** (`isEssential`) | Todo → Parte específica | Existencial específica (`ed(todo, parte)`) | O todo precisa **daquela** parte específica (ex.: `Carro` → `Chassis`). *Não implica inseparabilidade* (ex.: coletânea de artigos). |
| **Parte Mandatória** | Todo → Tipo da parte | Genérica (`todo` depende de *alguma* instância de `T`) | O todo precisa de *alguma* instância do tipo, trocável (ex.: `Carro` → `Motor`). |
| **Parte Inseparável** (`isInseparable`) | Parte → Todo específico | Existencial específica (`ed(parte, todo)`) | A parte só existe naquele todo específico (ex.: `Cérebro` → `Pessoa`; `Furo` → `Mesa`). *Não implica essencialidade!* |
| **Todo Mandatório** | Parte → Tipo do todo | Genérica (`parte` depende de *alguma* instância de `T`) | A parte precisa pertencer a *algum* todo daquele tipo, mas pode mudar de todo (ex.: `Coração` transplantável → `Pessoa`). |
| **Exclusividade / Compartilhamento** (`isShareable = false`) | Parte → Todos | Mereológica transitiva | `x` é parte exclusiva de `y` (`x <X y`) sse para todo `z` tal que `x < z`, então `z ≤ y` ou `y ≤ z` (permite sub-todos como `Sistema de Ignição` dentro de `Carro`). |

---

## 2. UFO-B: Eventos, Participações, Tempo, Situações e Causalidade

### 2.1 Estrutura Mereológica e Dependência de Participantes

- `Event` particiona-se (`{disjoint, complete}`) em `AtomicEvent` e
  `ComplexEvent` (composto por `2..*` subeventos).
- **Participação (`Participation`):** parte própria de um evento que é
  existencialmente dependente de um objeto participante.
- **Axiomas de Participação:**
  1. Se o evento `E` depende do objeto `X`, então toda subparte de `E` depende
     de `X` ou de uma parte própria de `X`.
  2. Se o evento `E` é uma participação de `X` e `E` é parte de `E'`, então `X`
     participa de `E'`.
- **Papéis Processuais (*Processual Roles*):** assim como `Qua-Individuals`
  induzem **Papéis Relacionais** (`«role»`), **Tipos de Participação** induzem
  **Papéis Processuais** (ex.: em uma mesma partida de futebol, um jogador pode
  ter uma participação `StrikerParticipation` induzindo `Striker` e outra
  `GoalkeeperParticipation` induzindo `Goalkeeper` em subintervalos distintos).

### 2.2 Qualidades de Eventos, Tempo e Relações de Allen

- Eventos podem portar qualidades (ex.: duração/extensão temporal, intensidade,
  violência).
- Todo evento `E` é enquadrado (`framed by`) por um **Intervalo de Tempo** `T`
  (com `begin` e `end` como valores na `TemporalDimension`).
- **Axioma temporal:** se `E` é parte de `E'`, então `interval(E)` é
  **subintervalo** de `interval(E')`.
- **Relações de Intervalos de Allen (7 relações básicas):** `before`, `meets`,
  `overlaps`, `starts`, `during`, `finishes`, `equals`.

### 2.3 Situações, Proposições, Condições Habilitadoras e Causalidade

- **Situação (`«situation»`):** recorte/instantâneo objetificado de uma porção
  da realidade em um instante/intervalo (pode envolver aspectos intrínsecos,
  relatores, qualidades ou outras situações). Todo evento liga uma
  `pre-situation` a uma `post-situation`.
- **Proposição (Abstrata):** enunciado lógico-linguístico que pode ser
  satisfeito (`satisfies`) por uma situação.
- **Condição Habilitadora (*Enabling Condition*):** proposição descrevendo
  condições necessárias e suficientes para um evento ocorrer:
  - `enables(S, E) ⇔ ∃S', c (pre-situation(S', E) ∧ partOf(S, S') ∧ enablingConditionOf(c, E) ∧ satisfies(S, c))`
- **Causalidade:**
  - `directly-causes(E, E') ⇔ ∃S (post-situation(E, S) ∧ enables(S, E'))`
  - `causes(E, E')` é o fecho transitivo de `directly-causes`.

### 2.4 Trajetórias Longitudinais (Borges et al., 2026)

- Quando o domínio precisa acompanhar evolução histórica de vínculos (ex.:
  concessão → suspensão → transferência → encerramento de bolsa ou contrato),
  guardar apenas o **estado atual (snapshot)** perde causalidade e histórico.
- Combinar: **Relator** (vínculo persistente) + **Eventos** (mudanças que
  encerram e instauram situações) + **Situações** (estados ao longo do tempo) +
  **Agregação Temporal / Trajetória** (preserva a identidade do acompanhamento
  longitudinal).

---

## 3. UFO-C: Entidades Sociais, Intencionais e Ações

- **Agentes:** portam momentos intencionais (`Belief`, `Desire`, `Intention`) e
  executam **Ações** (eventos intencionais: `AtomicAction`, `ComplexAction`,
  `CommunicativeAct`). Dividem-se em Agentes Físicos (`Person`) e Agentes
  Sociais (`Organization`, `Society`).
- **Objetos Sociais e Normas:** `NormativeDescription` (regras, contratos,
  políticas) que definem papéis, compromissos (`SocialCommitment`) e direitos
  (`SocialClaim`).
- **Armadilha clássica — Ações Agendadas (*Scheduled Actions*):**
  > **Ações agendadas NÃO são ocorrências de ação nem universais de ação —
  > não são ações!** São **compromissos sociais** (modos/relatores) de
  > instanciar determinado universal de ação em um intervalo de tempo futuro
  > (ex.: uma consulta marcada é um compromisso/agendamento; a consulta
  > efetivamente realizada é um evento/ação).

---

## 4. Padrões Ontológicos, OPLs e M-OPL

- **FOPs (*Foundational Ontology Patterns*):** padrões derivados diretamente da
  axiomatização da UFO (ex.: padrão de RoleMixin, padrão de Relator, padrão de
  Partição de Fases).
- **DROPs (*Domain-Related Ontology Patterns*):** padrões reutilizáveis de
  domínios de núcleo (*core ontologies*).
- **OPL (*Ontology Pattern Language*):** rede de padrões ontológicos + processo
  orientado para aplicá-los modularmente.
- **M-OPL (*Measurement OPL* — Barcellos, Falbo & Frauches, 2014):** 6 grupos de
  padrões para modelagem rigorosa de medições:
  1. *Measurable Entities* (`MEnt`, `TMElem`): entidades e elementos mensuráveis.
  2. *Measures* (`Mea`, `TMea`): medidas base vs. medidas derivadas.
  3. *Measurement Units & Scales* (`MUnit&Scale`, `MScale`, `MUnit`, `TMScale`):
     escalas e unidades que particionam a escala.
  4. *Measurement Procedures*: procedimentos de coleta.
  5. *Measurement Planning* (`MPI`, `TMGoal`, `INeed`, `Ind`): objetivos e
     necessidades de informação.
  6. *Measurement & Analysis* (`Meas`): coleta efetiva (evento de medição) e
     análise de dados.
