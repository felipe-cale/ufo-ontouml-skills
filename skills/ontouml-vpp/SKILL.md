---
name: ontouml-vpp
description: Criar, acessar, editar e verificar projetos VPP nativos do Visual Paradigm com o plugin OntoUML, estereótipos fundamentados na UFO, exportação JSON e conferência após salvar e reabrir, independentemente do domínio.
---

# OntoUML no Visual Paradigm

Produzir um VPP nativo, editável e reconhecido pelo plugin OntoUML. Preservar o domínio e o escopo pedidos. Esta skill contém conhecimento de ferramental e verificação, sem pressupor conceitos de uma aplicação específica.

## Direcionamento de execução

Usar a API Java do Visual Paradigm e o plugin OntoUML, pelo host `com.vp.cmd.Plugin`, como caminho padrão de criação, edição e verificação. Não abrir nem controlar a interface apenas para iniciar um modelo novo: o recurso `assets/empty-project.vpp` fornece uma base nativa vazia, já conferida, que o wrapper copia para a sessão. Em `build`, omitir `-ProjectPath` usa essa base. Um VPP vazio alternativo pode ser informado explicitamente.

Se a base estiver ausente ou incompatível, investigar primeiro os recursos da skill e o procedimento anterior indicado pelo usuário. Inspecionar qualquer candidato em cópia antes de usá-lo; não importar conteúdo de outro domínio. Controle de tela é uma alternativa quando a API não atende à operação ou quando o usuário o solicita; explicar a necessidade concreta antes de acionar a interface. Não confundir o requisito técnico de uma base VPP com necessidade de controlar o computador.

## Escolher o caminho

- **Inspecionar:** modo `inspect` do adaptador, sobre uma cópia, gerando inventário, JSON e imagens. Ler [operação nativa](references/native-workflow.md).
- **Criar:** preparar JSON do plugin, importar em cópia da base vazia incluída, salvar novo VPP e inspecionar em um segundo processo, pela API Java. Ler [operação nativa](references/native-workflow.md) e [JSON e API](references/json-and-api.md).
- **Editar:** inspecionar primeiro, preservar backup e usar IDs nativos e API para alterações pontuais. O construtor incluído exige projeto vazio e não atualiza projetos existentes. Reimportar JSON com IDs externos pode duplicar elementos.
- **Verificar:** ler [validação](references/validation.md). Distinguir persistência nativa, verificação estrutural e justificativa UFO.
- **Conferir ou corrigir aparência do plugin:** ler [aparência nativa](references/appearance.md). Aplicar Smart Coloring e conferir a marca OntoUML do diagrama, além do estereótipo semântico. O modo `style` corrige uma cópia sem reconstruir o domínio.

## Regras essenciais

1. Descobrir caminhos e versões reais de VP, JDK e plugin. A combinação exercitada foi VP CE 18.1 e plugin 0.5.3; não assumir compatibilidade de APIs internas com outras versões.
2. Aplicar estereótipos reais do plugin, não inserir `«kind»` no nome nem substituir modelo por imagem. Escolher estereótipos por análise conceitual, não pelo nome de classe OWL ou tabela.
3. Executar pela API Java e pelo host `com.vp.cmd.Plugin` por padrão. Os scripts não precisam de controle de tela. Se a operação exigir interface, seguir as instruções de computer use disponíveis no chat.
4. JSON é intermediário. Salvar pela API nativa e reabrir antes de entregar. Não renomear JSON/XML para `.vpp` nem editar diretamente seu banco interno.
5. A importação pode perder documentação, sobrescrever `restrictedTo` e deixar tipos das pontas de associação vazios. O adaptador restaura esses campos a partir da especificação; conferir a persistência após reabrir.
6. Verificar o export do modelo **reaberto**, além do JSON de entrada, e inspecionar as imagens dos diagramas pertinentes.
7. Zero achados estruturais não garante que nenhuma premissa da UFO foi violada. Relatar a evidência obtida e as interpretações conceituais que a ferramenta não decide.
8. Não acrescentar padrões, classes, exemplos, invariantes executáveis ou OWL sem necessidade do pedido. Exemplos não são testes executados pelo verificador de classes.
9. `applyStereotype` não garante a aparência do plugin em execução sem interface. Usar `SmartColoringUtils.paint(IClassUIModel)` da instalação real após criar/restaurar as views; conferir cores e marca de diagrama após reabrir. Não substituir a paleta oficial por uma aproximação manual. `inspect` não deve repintar para disfarçar aparência não persistida.
10. Conferir especificação textual de cada `ConstraintElement` e `customText` de cada view de nota, além da documentação. São campos independentes; o inventário `constraints`/`noteViews` os registra. Uma multiplicidade correta não elimina uma regra textual contraditória. Ver [validação](references/validation.md).

## Recursos

- `scripts/Invoke-OntoumlVpp.ps1`: compila/instala o adaptador próprio e executa `build`/`style`/`inspect`, com cópia de entrada, log e hash. Não instala nem atualiza o plugin oficial.
- `scripts/OntoumlVppBridge.java`: importação pelo plugin, save nativo, inventário e exportação. `inspect` não salva o projeto.
- `scripts/verify_ontouml.mjs`: verifica em endpoint informado explicitamente, registrando resposta e hash. Sem servidor externo padrão.
- `assets/minimal-project.json`: exemplo técnico fictício de biblioteca para testar o fluxo; não é padrão a impor a outros domínios.
- `assets/empty-project.vpp`: base nativa vazia para novos modelos; não contém classes, associações nem diagramas de domínio. O wrapper preserva o arquivo original e trabalha em cópia.

## Encerramento

Conferir inventário, tipos, estereótipos, associações, multiplicidades, hierarquias, conjuntos e diagramas pertinentes. Registrar versões, save/reopen, achados estruturais e limites conceituais. Entregar o VPP e somente os complementos solicitados.
