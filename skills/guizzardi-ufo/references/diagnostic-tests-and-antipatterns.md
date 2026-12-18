# Testes Diagnósticos, Antipadrões e Fronteira gUFO

Protocolo prático para auditar modelos conceituais em UFO/OntoUML 2.0, detectar
antipadrões clássicos (Sales & Guizzardi, 2015, `antipatterns-2015`) e manter a
fronteira limpa entre ontologia conceitual e implementação operacional.

## 1. Sete Testes Diagnósticos Fundamentais

Aplicar somente os testes pertinentes ao elemento sob análise:

1. **Teste de Identidade (Sortal vs. Não-Sortal / Ultimate Sortal):**
   - *Pergunta:* "O que torna dois indivíduos desta classe o *mesmo* indivíduo
     ao longo do tempo?"
   - *Armadilha:* UUID, chave primária de banco ou CPF/SKU técnico **não** é por
     si só princípio de identidade ontológico.
   - Se a classe agrupa indivíduos com critérios de identidade distintos (ex.:
     `Cliente` = `Pessoa` ou `Organização`), ela é **não-sortal** (`category`,
     `mixin`, `roleMixin`, `phaseMixin`).

2. **Teste de Rigidez Modal (Rígido vs. Antirrígido vs. Semirrígido):**
   - *Pergunta:* "Um indivíduo $x$ que instancia $T$ pode deixar de ser $T$ (ou
     ter existido antes sem ser $T$) mantendo sua mesma identidade?"
   - **Não** (para todos os $x$): **Rígido** (`kind`, `subkind`, `category`,
     etc.).
   - **Sim** (para todos os $x$): **Antirrígido** (`phase`, `role`,
     `phaseMixin`, `roleMixin`, `historicalRole`, `historicalRoleMixin`).
   - **Sim para uns, Não para outros:** **Semirrígido** (`mixin`).

3. **Teste Fase vs. Papel (`phase` vs. `role` vs. `historicalRole`):**
   - A condição de mudança é **intrínseca** ao indivíduo (idade, estado clínico,
     faixa glicêmica, vivo/morto)? → `«phase»` (ou `«phaseMixin»`), sempre em
     **partição** (`GeneralizationSet` `disjoint` e `complete` com ≥ 2 fases).
   - A condição depende de uma **relação externa ativa** com outra entidade
     (contrato, vínculo, matrícula)? → `«role»` (ou `«roleMixin»`).
   - A condição decorre de **participação em evento passado** (mesmo após o
     evento encerrar)? → `«historicalRole»` (ou `«historicalRoleMixin»`).

4. **Teste Relator vs. Evento (`relator` vs. `event`):**
   - *Pergunta:* "Isso *persiste* ao longo de um intervalo podendo mudar de estado
     (ex.: contrato ativo → suspenso → encerrado), ou isso *acontece* no tempo
     com partes temporais e permanece imutável após ocorrer?"
   - Persiste e medeia direitos/deveres/vínculos contínuos → **`«relator»`**
     (endurante).
   - Acontece/ocorre (pagamento, medição, consulta, entrega) → **`«event»`**
     (perdurante, UFO-B).

5. **Teste de Truthmaker de Relações (`relator` vs. `extrinsic-mode` vs. `comparative`):**
   - Depende apenas da comparação de qualidades intrínsecas? → `«comparative»`
     (sem relator).
   - Há apenas dependência unilateral (um momento inerente em A que depende de
     B, sem feixe recíproco)? → `«mode»` (`extrinsic-mode`) + `«characterization»`
     + `«externalDependence»`.
   - Há vínculo bilateral/multilateral com conteúdo próprio (feixe de
     compromissos/direitos ou contexto relacional reificável)? → `«relator»` +
     `«mediation»` (+ `«material»` derivada se desejado).
   - *Armadilha:* Tabela associativa N:N ou chave estrangeira em SQL **não**
     prova existência de relator.

6. **Teste Qualidade Reificada vs. Atributo/Datatype:**
   - Precisamos referenciar a qualidade individualmente (histórico de valores,
     medições sobre ela, múltiplas dimensões ou relações próprias)? → modelar
     como classe `«quality»` + `«characterization»`.
   - Basta registrar um valor escalar simples no portador? → atributo tipado por
     `«datatype»` / `«enumeration»` (atalho válido em OntoUML, desde que o tipo
     nativo do atributo esteja corretamente vinculado).

7. **Teste Entidade Real vs. Artefato Informacional:**
   - *Pergunta:* "Se o registro no sistema for editado ou apagado, o fenômeno no
     mundo real mudou?"
   - Se não mudou, separar o fenômeno/evento/qualidade real do
     registro/documento (`information-artifact-2014`) e explicitar a relação
     representacional/histórica.

8. **Teste Ação Agendada vs. Ocorrência de Ação (UFO-C / UFO-B):**
   - *Pergunta:* "Isso já aconteceu no tempo ou é um compromisso de realizar uma
     ação em um intervalo futuro (que pode ser cancelado ou não ocorrer)?"
   - Agendamento/compromisso futuro → **relator/compromisso social** (UFO-C),
     **não** `«event»`! Somente a execução efetiva é `«event»`/ação (UFO-B).

9. **Teste de Propriedades Secundárias Parte-Todo (Cap. 5 UFO-A):**
   - Distinguir sempre: (a) Todo exige **aquela** parte específica (`isEssential`)
     vs. *alguma* parte do tipo (mandatória); (b) Parte exige **aquele** todo
     específico (`isInseparable`) vs. *algum* todo do tipo (todo mandatório);
     (c) Transitividade só se sustenta dentro do mesmo tipo meronímico (nunca
     cruzar `componentOf` com `memberOf`).

10. **Teste Snapshot vs. Trajetória Longitudinal (UFO-B):**
    - *Pergunta:* "Se guardarmos apenas o estado atual, qual informação histórica
      ou causal desaparece?"
    - Se transições (concessão, suspensão, transferência, encerramento) importam
      para o domínio, modelar `«event»` + `«situation»` além do `«relator»`.

## 2. Catálogo de Antipadrões OntoUML (Sales & Guizzardi, 2015)

Sempre inspecionar o modelo procurando estas estruturas problemáticas:

| Antipadrão | Sintoma estrutural | Diagnóstico e correção mínima |
| :--- | :--- | :--- |
| **`FreeRole`** | `«role»` sem nenhuma relação de dependência (`mediation`, `material`, `externalDependence`). | Verificar se falta o relator/vínculo ou se na verdade é `«phase»` ou `«subkind»`. |
| **`UndefPhase` / Fase isolada** | `«phase»` fora de `GeneralizationSet` `disjoint` e `complete` (ou com apenas 1 fase). | Completar a partição de fases (ex.: `Ativo`/`Inativo`) ou reclassificar como `«role»`/`«subkind»`. |
| **`DepPhase`** | `«phase»` com dependência relacional obrigatória (como se fosse papel). | Se a condição de entrada é relacional, mudar para `«role»`; se é intrínseca com consequência relacional, separar. |
| **`MixRig` / `MixIden`** | `«category»`/`«mixin»`/`«roleMixin»` com subtipos incompatíveis ou sem subtipos sortais que forneçam identidade. | Garantir que instâncias de não-sortais sempre instanciem algum sortal compatível; usar `«roleMixin»` com subtipos `«role»` em cada `«kind»`. |
| **`RelSpec`** | Relação especializada ou duplicada sem coerência com o relator / subtipos. | Revisar `subsets`/`redefines` e se há 1 relator ou 2 relatores distintos. |
| **`WholeOver` / `BinOver`** | Mesma entidade podendo ocupar pontas incompatíveis de uma associação ou meronímia (ex.: ser parte de si mesma ou ambos os lados de um relator irreflexivo). | Avaliar restrição de irreflexividade/disjunção de papéis ou separar os papéis mediados. |
| **`HomoFunc`** | `«componentOf»` ligando um único tipo de parte (homogêneo) ao todo. | Conferir se o todo é na verdade um `«collective»` (`«memberOf»`) ou se faltam outros componentes heterogêneos. |
| **Vazamento de DB/ORM** | `cascade delete` modelado como `«componentOf»`; tabela N:N modelada automaticamente como `«relator»`; PK tratada como princípio de identidade. | Refazer a análise a partir do domínio real, não do esquema relacional. |
| **Confusão Tipo-Instância** | Tipo de 2ª ordem (ex.: `ModeloDeCarro`) modelado como `«kind»` com associação comum para `Carro`. | Usar MLT (`«type»` com `order = 2` + `«instantiation»` / `isPowertype`). |

## 3. Fronteira Ontologia Conceitual vs. gUFO / OWL / Operacional

1. **OWL / Mundo Aberto (OWA):** ausência de tripla ou restrição em OWL não
   prova inexistência nem cardinalidade `0` no domínio conceitual. Cardinalidades
   conceituais devem vir de premissas do domínio, não de limitações do banco ou
   de omissões de OWA.
2. **Mapeamento conceitual → gUFO (`gufo-2026`):**
   - `Endurant` / `FunctionalComplex` / `Collective` / `Quantity` / `Relator` /
     `IntrinsicMode` / `ExtrinsicMode` / `Quality` → subclasses correspondentes
     em `gufo:`.
   - `Event` / `Situation` → `gufo:Event` / `gufo:Situation`.
   - `«mediation»` → `gufo:mediates`; `«characterization»` → `gufo:inheresIn`;
     `«externalDependence»` → `gufo:externallyDependsOn`; `«participation»` →
     `gufo:participatedIn`; `«creation»` → `gufo:wasCreatedIn`; `«termination»` →
     `gufo:wasTerminatedIn`; `«instantiation»` → `gufo:categorizes` /
     `rdf:type`.
3. **Verificação estrutural vs. adequação ontológica:**
   - O verificador do plugin OntoUML checa sintaxe e restrições formais do
     perfil. **Zero achados estruturais não prova que o modelo está
     ontologicamente correto** (ex.: trocar `phase` por `subkind` ou `event` por
     `relator` pode passar sem erros sintáticos, mas violar a semântica do
     domínio).
