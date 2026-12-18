# Taxonomia UFO e OntoUML 2.0

Referência consolidada com base em Guizzardi (2005), Guizzardi et al. (2018,
2021 `types-2021`, 2022 `ufo-2022`), Fonseca et al. (2019 `relations-2019`),
Benevides et al. (2019 `events-2019`), Carvalho et al. (2017 MLT) e Almeida et
al. (2020/2026 `gufo-2026`).

## 1. Evolução crítica: Tese (2005 / OntoUML 1.0) → OntoUML 2.0 / UFO-2022

Não tratar a tese de 2005 como única fonte sem contrastar com OntoUML 2.0:

1. **Ortogonalidade entre natureza ontológica (`restrictedTo`) e classificação:**
   Em 2005, `kind`, `subkind`, `phase`, `role`, `category`, `mixin` e `roleMixin`
   focavam em substanciais (`functional-complex`). Em OntoUML 2.0 (`types-2021`,
   `ufo-2022`), **qualquer natureza de endurante** (`functional-complex`,
   `collective`, `quantity`, `relator`, `intrinsic-mode`, `extrinsic-mode`,
   `quality`) pode ter `subkind`, `phase`, `role`, `historicalRole`, `category`,
   `mixin`, `phaseMixin`, `roleMixin` e `historicalRoleMixin`.
   - Exemplo: `ActiveContract` e `TerminatedContract` podem ser `«phase»` com
     `restrictedTo: ["relator"]` especializando `Contract` (`«relator»`).
2. **Novos estereótipos de classe em OntoUML 2.0:**
   - `«phaseMixin»`: antirrígido, não-sortal, condição intrínseca (ex.:
     `LivingEntity` / `DeceasedEntity` cruzando múltiplos kinds).
   - `«historicalRole»` e `«historicalRoleMixin»`: antirrígidos, com dependência
     relacional **histórica** (participação em evento passado, ex.: `Author`,
     `Witness`, `FormerEmployee`).
   - `«event»` e `«situation»` (UFO-B) e `«type»` (MLT / tipos de ordem > 1).
3. **Refinamento de momentos e relações (`relations-2019`, `ufo-2022`):**
   - Separação explícita entre **modo intrínseco** (`intrinsic-mode`), **modo
     extrínseco** (`extrinsic-mode`) e **relator** (`relator`).
   - Separação de relações **comparativas** (`«comparative»`) das relações
     formais estruturais (em 2005 ambas eram frequentemente agrupadas sob
     `«formal»`).

## 2. Dicotomia de Indivíduos: Endurantes vs. Perdurantes

| Dimensão | Endurante (UFO-A) | Perdurante / Evento (UFO-B) |
| :--- | :--- | :--- |
| Existência no tempo | Presente integralmente em cada instante em que existe; sem partes temporais. | Desdobra-se no tempo; possui partes temporais. |
| Mudança | Pode mudar propriedades qualitativas mantendo identidade. | Imutável em suas propriedades uma vez ocorrido. |
| Exemplos | `Pessoa`, `Contrato`, `Sintoma`, `Peso de João`, `Empresa`. | `Consulta`, `Pagamento`, `Nascimento`, `Transferência`. |

## 3. Estereótipos de Classes de Endurantes (OntoUML 2.0)

### 3.1 Sortais Últimos (Ultimate Sortals — fornecem princípio de identidade)

Todo indivíduo endurante instancia **exatamente um** Ultimate Sortal (rígido,
sortal, fornece princípio de identidade):

| Estereótipo | Natureza (`restrictedTo`) | Exemplo |
| :--- | :--- | :--- |
| `«kind»` | `functional-complex` | `Person`, `Organization`, `Vehicle` |
| `«collective»` | `collective` | `Forest`, `Team`, `DeckOfCards` |
| `«quantity»` | `quantity` | `Water`, `Gold`, `Blood` |
| `«relator»` | `relator` | `Marriage`, `Employment`, `Enrollment` |
| `«mode»` | `intrinsic-mode` ou `extrinsic-mode` | `Headache` (intr.), `OwnershipClaim` (extr.) |
| `«quality»` | `quality` | `Weight`, `BloodGlucoseLevel`, `Color` |

### 3.2 Demais Estereótipos de Endurantes (Metapropriedades)

| Estereótipo | Sortal? | Rigidez | Condição / Dependência | Uso típico |
| :--- | :--- | :--- | :--- | :--- |
| `«subkind»` | Sim (herda PI) | Rígido | Intrínseca | `PhysicalPerson`, `LegalPerson` |
| `«phase»` | Sim (herda PI) | Antirrígido | Intrínseca (sempre em partição disjunta e completa) | `Child` / `Adult` / `Elder` |
| `«role»` | Sim (herda PI) | Antirrígido | Relacional (ativa / presente) | `Student`, `Patient`, `Employee` |
| `«historicalRole»` | Sim (herda PI) | Antirrígido | Relacional histórica (evento passado) | `Author`, `Witness`, `Victim` |
| `«category»` | Não | Rígido | Agrupa propriedades rígidas de múltiplos kinds | `PhysicalObject`, `Agent` |
| `«mixin»` | Não | Semirrígido | Rígido para alguns kinds, antirrígido para outros | `Seatable` (cadeira vs. caixa) |
| `«phaseMixin»` | Não | Antirrígido | Intrínseca, cruzando múltiplos kinds | `ActiveAsset` / `InactiveAsset` |
| `«roleMixin»` | Não | Antirrígido | Relacional ativa, cruzando múltiplos kinds | `Customer` (`Person` ou `Org`) |
| `«historicalRoleMixin»` | Não | Antirrígido | Relacional histórica, cruzando múltiplos kinds | `EventParticipant` |

### 3.3 Regras Axiomáticas de Especialização (Catálogo UFO-A)

Regras formais canônicas (Guizzardi, 2005; Guizzardi et al., 2021/2022):

- **K1:** Um `«kind»` **não pode** ser supertipo de um Não-Sortal (`category`, `mixin`, `roleMixin`, `phaseMixin`).
- **K2:** Um indivíduo endurante **não pode** instanciar mais de um Ultimate Sortal (princípio de identidade único).
- **K3:** Um `«kind»` **não pode** ser subtipo de outro `«kind»`.
- **K4:** Especialização múltipla é permitida, mas um tipo **não pode** ter múltiplos `«kind»` como supertipos (nem herdar princípios de identidade incompatíveis).
- **SK1:** `«subkind»` ocorre como especialização direta de `kind`/`subkind` ou em conjunto de generalizações sob `kind`/`subkind`.
- **NR / AR / SR:** Não-rigidez é a negação lógica de rigidez (não se aplica necessariamente a pelo menos uma instância); **antirrígido** não se aplica necessariamente a nenhuma instância; **semirrígido** é rígido para algumas instâncias e contingente para outras.
- **AReK (para sortais antirrígidos):** Todo **sortal** antirrígido (`role`, `phase`, `historicalRole`) **deve** especializar (direta ou indiretamente) um único Ultimate Sortal. *(Nota: não-sortais antirrígidos como `roleMixin` e `phaseMixin` cruzam múltiplos kinds.)*
- **AReR / RM2:** Um tipo **antirrígido** **NUNCA** pode ser supertipo de um tipo **rígido** (ex.: `«roleMixin»` não pode ser supertipo de `«category»`; `«role»` não pode ser supertipo de `«subkind»`).
- **RO1 / PH:** `«role»` tem condição de especialização **relacional**; `«phase»` tem condição **intrínseca** e aparece sempre em uma **Partição de Fases** (`disjoint, complete`, ≥ 2 fases).
- **C1 / C2 / C3:** Como `«kind»`s são disjuntos, os subtipos de uma `«category»` formam um conjunto de generalização **disjunto**, raramente completo (`C2`); um `«kind»` pode especializar múltiplas `«category»` (`C3`).
- **M1 / M2:** Todo `«mixin»` é semirrígido (deve ter ao menos um subtipo rígido e um não-rígido); seus subtipos de kinds distintos formam conjunto **disjunto**, raramente completo.
- **Compatibilidade de Natureza (`restrictedTo`):** A natureza do subtipo deve ser subconjunto da natureza do supertipo.

## 4. Momentos, Inerência, Qualidades, Qua-Indivíduos e Relatores

Fundamentação formal (Guizzardi et al., 2021/2022, §2.8–§2.12):

- **Dependência existencial (`ed(x, y)`):** necessariamente, se `x` existe, então `y` existe. Independência: `ind(x, y) ⇔ ¬ed(x, y) ∧ ¬ed(y, x)`.
- **Princípio da Não-Migração (`inheresIn`):** um momento **nunca** pode trocar de portador: `inheresIn(x, y) ∧ inheresIn(x, z) → y = z`.
- **Cadeias de Inerência e Portador Último (*Ultimate Bearer*):** um momento pode inerir em outro momento, mas toda cadeia converge para um único Portador Último (não-momento). Ex.: o *Brilho* inere na *Cor*, que inere na *Maçã* (portador último de ambos).
- **Qualidade Simples vs. Complexa e Estruturas de Qualidade:**
  - `QualityStructure = QualityDimension ∨ QualityDomain` (disjuntos).
  - **Qualidade Simples** (ex.: `Peso`): não porta outros momentos; associa-se a uma **Quality Dimension** unidimensional.
  - **Qualidade Complexa** (ex.: `Cor = Hue × Saturation × Brightness`): composta por Qualidades Simples que nela inerem (nunca duas do mesmo tipo); associa-se a um **Quality Domain** (produto cartesiano de dimensões).
  - **Restrição por subtipo:** se `t'` especializa `t`, sua estrutura de qualidade é um subconjunto próprio da estrutura de `t` (ex.: `SkinColor ⊂ ColorSpace`).
  - **Quale (`hasValue`):** relação funcional que mapeia cada qualidade individual a exatamente um ponto/região (abstrato) na estrutura de qualidade.
- **Modo Intrínseco (`«mode»`, `intrinsic-mode`):** momento dependente de um único portador, sem mapeamento direto em espaço dimensional único (ex.: habilidade, crença, intenção, sintoma, disposição).
- **Modo Extrínseco (`«mode»`, `extrinsic-mode`):** inere em **um** portador (`«characterization»`) e depende externamente (`«externalDependence»`) de outro indivíduo `y` que é existencialmente independente do portador (ex.: compromisso conjugal de João depende de Maria). Fundado em um evento (`foundedBy`).
- **Qua-Indivíduo (`quaIndividualOf(x, y)`):** soma mereológica de todos os Modos Extrínsecos de `y` que compartilham a mesma fundação (mesmo evento). Ex.: `João-qua-marido-de-Maria`. É único por particular.
- **Relator (`«relator»`):** soma mereológica de **pelo menos dois Qua-Indivíduos** mutuamente dependentes com a mesma fundação (evento), mediando (`«mediation»`) seus respectivos portadores e atuando como *truthmaker* de relações materiais (`«material»` + `«derivation»`).

## 5. Taxonomia de Relações (OntoUML 2.0)

### 5.1 Dependência Existencial e Relações de Domínio (UFO-A)

| Estereótipo | Origem → Destino | Semântica / Restrição |
| :--- | :--- | :--- |
| `«characterization»` | Momento (`quality`, `mode`) → Portador | Inerência (1 portador; imutável). |
| `«mediation»` | `«relator»` → Relatado (geralmente `«role»`/`«roleMixin»`) | Dependência existencial do relator sobre cada ponta mediada (ao menos 2 pontas ou soma ≥ 2). |
| `«externalDependence»` | `«mode»` (`extrinsic-mode`) → Entidade externa | **Nunca** usar entre dois `functional-complex` diretamente! |
| `«material»` | Endurante ↔ Endurante | Relação derivada de um truthmaker (`«relator»` via `«derivation»`, ou `extrinsic-mode`, ou evento). |
| `«comparative»` | Endurante ↔ Endurante | Fundamentada exclusivamente em qualidades intrínsecas (ex.: `maisPesadoQue`). Não exige relator. |

### 5.2 Relações Parte-Todo (Meronímia em UFO-A)

| Estereótipo | Parte → Todo | Critério ontológico |
| :--- | :--- | :--- |
| `«componentOf»` | `functional-complex` → `functional-complex` | Partes heterogêneas com papéis funcionais distintos no todo (ex.: `Motor` → `Carro`). |
| `«memberOf»` | Membro (`functional-complex` ou `collective`) → `collective` | Estrutura uniforme; membros desempenham o mesmo papel (ex.: `Árvore` → `Floresta`). |
| `«subCollectionOf»` | `collective` → `collective` | Subconjunto de coleção (ex.: `Batalhão` → `Exército`). |
| `«subQuantityOf»` | `quantity` → `quantity` | Porções homeômeras de matéria (ex.: `Álcool` → `Vinho`, `quantities-2010`). |

Metapropriedades meronímicas relevantes: `isEssential`, `isInseparable`,
`isImmutablePart`, `isImmutableWhole`, `isShareable`.

### 5.3 Eventos e Situações (UFO-B)

- `«event»`: perdurante (ex.: `ConsultaMedica`, `Pagamento`).
- `«situation»`: estado de coisas que pode vigorar em um intervalo de tempo
  (ex.: `SituacaoDeHipoglicemia`, `ContratoInadimplente`).
- Relações UFO-B:
  - `«participation»`: `event` → `endurant` (ou `«participational»` para parte de
    evento associada a participante).
  - `«creation»`: `event` → `endurant` (cria o endurante).
  - `«termination»`: `event` → `endurant` (encerra a existência do endurante).
  - `«historicalDependence»`: entidade/evento → evento/entidade anterior de que
    depende historicamente.
  - `«triggers»`: `situation` → `event`.
  - `«bringsAbout»`: `event` → `situation`.
  - `«manifestation»`: `event` → `mode`/`quality` (disposição que se manifesta
    no evento).

### 5.4 Entidades Sociais, Intencionais (UFO-C) e Artefatos Informacionais

- **Agentes:** entidades capazes de portar momentos intencionais (`Belief`,
  `Desire`, `Intention`) e realizar ações (`Action` = evento intencional). Podem
  ser agentes físicos (`Person`) ou sociais (`Organization`, `NormativeAgent`).
- **Compromissos e Direitos Sociais (`SocialCommitment`, `SocialClaim`):**
  modos extrínsecos intencionais que frequentemente compõem relatores sociais
  (contratos, matrículas, vínculos).
- **Artefatos Informacionais (`information-artifact-2014`):** distinguir
  rigorosamente o **fenômeno/entidade real** (ex.: a glicemia real do paciente
  em $t$, ou o casamento) do **registro/documento informacional** que o descreve
  (ex.: `RegistroGlicemico`, `CertidaoDeCasamento`). Um registro pode ser
  editado, corrigido ou estar incorreto sem alterar o evento passado real.

### 5.5 Modelagem Multinível (MLT / Higher-Order Types)

- `«type»` (com `order` > 1, ex.: `order = 2`): classe cujas instâncias são
  **tipos** (ex.: `ModeloDeVeiculo`, `EspecieBiologica`, `TipoDeProduto`).
- `«instantiation»`: conecta o tipo de ordem superior (`«type»`) aos seus
  tipos-instância (ou ao supertipo base quando combinado com `isPowertype`).
- Evitar modelar tipos de 2ª ordem como `«kind»` de 1ª ordem ligados por uma
  associação comum quando a semântica real é instanciação/categorização.
