# Verificação e análise UFO

## Evidências distintas

1. **Persistência:** VPP salvo reabre; estereótipos reais, atributos/tipos, associações/pontas, multiplicidades, hierarquias, conjuntos e views persistem. Comparar fonte/export por correspondências e caminhos, não igualdade dos IDs gerados.
2. **Estrutura OntoUML:** Check Model ou API do servidor escolhido. Registrar resposta e versão/data/endpoint. Check Diagram filtra achados associados aos elementos do diagrama. HTTP 200 sem lista reconhecível não prova aprovação; indisponibilidade significa não executado.
3. **Conceitos UFO:** justificar identidade, rigidez, dependência, natureza dos indivíduos, relações e restrições pertinentes ao domínio e às questões de competência. Zero achados estruturais não garante correção ontológica integral.

## Conferência

- Usar `native-audit.json` e `native-export.json` de uma execução `inspect` posterior ao save.
- Conferir classes/metapropriedades, atributos/tipos, cardinalidades e tipos nativos das pontas, não apenas desenho de conector.
- Em atributos, conferir `typeId` nativo e `propertyType` no export do plugin. Um `typeName` escrito como texto pode parecer correto e ainda exportar `propertyType=null`; o verificador estrutural pode não apontar isso. Vincular o atributo a um DataType/Enumeration/Class nativo apropriado e conferir após reabrir.
- Conferir direção de generalizações e completude/disjunção de conjuntos; justificar suas restrições.
- Inspecionar todas as imagens pertinentes: texto cortado, atributos ocultos, ícones no lugar do texto, sobreposição e cardinalidades deslocadas.
- Quando a aparência do plugin for parte da entrega, comparar `official-plugin-appearance.json` com as cores `classViews.fillRGB` do inventário reaberto, conferir `isOntoUMLDiagram` e inspecionar as imagens. Não executar pintura durante `inspect`, pois isso mascararia cores não salvas. Ver [appearance.md](appearance.md).
- Exemplos: conferir classificadores, slots/features/valores e links separadamente; o verificador de classes não os executa.
- Ao trocar classificadores de instâncias na API do VP CE18.1, `removeClassifier` pode apagar slots dos atributos herdados, mesmo quando o novo classificador é subtipo do anterior. Preservar os slots antes da operação (destacar e reanexar quando necessário) e comparar IDs, features e valores após salvar/reabrir. Atualizar somente o texto de uma instância não testa essa preservação.
- Textos nativos: comparar separadamente `IConstraintElement.getSpecification().getValueAsString()`, documentação/descrição e `IShapeUIModel.getCustomText()` de cada view de nota. Atualizar o elemento semântico não atualiza necessariamente esses campos independentes. O inventário inclui `constraints` e `noteViews`; registrar nulos sem confundi-los com textos vazios inspecionados.
- Ao renomear um tipo, substituir identificadores completos, sem trocar trechos dentro de nomes de associações. Conferir os identificadores usados nas expressões e nas notas contra o modelo; legenda de slot deve apontar ao objeto que realmente possui a feature.
- Em edição pontual, comparar inventário antes/depois para preservar elementos fora do pedido.

## Perguntas conceituais úteis

Aplicar somente as pertinentes; não ampliar o domínio para completar uma lista.

- Que princípio de identidade é fornecido/herdado? Identificador técnico não é por si só princípio ontológico.
- A classificação é necessária ou pode mudar? Não escolher papel/fase somente porque indica condição atual.
- Subtipos sortais herdam identidade compatível? Tipos não sortais não fornecem esse princípio.
- Qual dependência fundamenta modo, qualidade ou relator? Tabela associativa/chave estrangeira não prova relator.
- Associação material possui fundamentação adequada? Não aplicar `material` a toda relação.
- Parte/todo é sustentado pelo domínio? Cascade de persistência não implica composição ontológica.
- Distinguir entidade, informação sobre entidade, qualidade e literal, sem impor equivalências.
- Cardinalidades vêm de axioma, código, evidência ou hipótese? Ausência de tripla OWL sob mundo aberto não prova inexistência.

## Serviço

O plugin pode processar modelos remotamente e permite servidor próprio. Usar configuração/autorização pertinente à tarefa; não enviar modelos privados de outro projeto porque um trabalho anterior usou servidor público.

```powershell
& '<node do ambiente>' '<skill>/scripts/verify_ontouml.mjs' `
  --input '<qa-reopen>/native-export.json' `
  --output '<qa-reopen>/structural-verification.json' `
  --endpoint 'http://localhost:3000/v1/verify'
```

Porta/endereço são ilustrativos. Descobrir servidor real. Contrato exercitado: POST `/v1/verify`, corpo `{ "options": null, "project": ... }`, lista em `result`. Confirmar versão no [OntoUML Server](https://github.com/OntoUML/ontouml-server).

No teste sintético de 2 nov. 2026, `http://api.ontouml.org/v1/verify` respondeu; a tentativa HTTPS falhou na conexão. Isso não autoriza trocar automaticamente HTTPS por HTTP para modelos privados, nem desabilitar verificação TLS. Usar servidor apropriado à tarefa.

Comunicar o que passou, falhou e não foi executado. Exemplo: “Salvo e reaberto, estereótipos e relações conferidos; o serviço não retornou achados estruturais; as escolhas conceituais estão justificadas nas condições descritas.” Evitar “UFO 100% garantida”.
