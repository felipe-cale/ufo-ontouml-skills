# Aparência nativa do plugin OntoUML

Ler quando o usuário pedir a aparência do plugin, comparar um VPP de referência
ou quando uma construção por API deixar todas as classes com a cor padrão do VP.
Estereótipo real, natureza `restrictedTo`, marca do diagrama e pintura são
aspectos distintos. Um nome contendo «kind» ou uma cor semelhante não prova
nenhum deles sozinho.

## Aplicar pela implementação instalada

Na versão 0.5.3, eventos da interface chamam a coloração automática. O caminho
headless pode aplicar estereótipos sem executar esses eventos nas views criadas.
Depois de restaurar as naturezas e criar as views, chamar:

```java
SmartColoringUtils.paint((IClassUIModel) view);
Diagram.setOntoumlDiagram(diagram);
```

Usar as classes do plugin oficial:
`it.unibz.inf.ontouml.vp.utils.SmartColoringUtils` e
`it.unibz.inf.ontouml.vp.model.uml.Diagram`. Marcar apenas diagramas que contêm
classes OntoUML reais; percorrer `view.getModelElement()` e conferir
`Class.isOntoumlClass`. Na implementação 0.5.3 examinada,
`Diagram.containsOntoumlElements` passa views ao predicado que espera elementos
semânticos, podendo retornar falso; não usá-lo como única evidência.

O overload `paint(IClassUIModel)` aplica a paleta oficial diretamente; o overload
`paint(IClass)` depende da preferência de coloração automática do projeto. A
paleta depende também de `restrictedTo`, não apenas do nome do estereótipo.
Exemplos desta versão: objetos funcionais complexos/quantidades em rosa,
relatores em verde, qualidades em azul, entidades abstratas em branco; tipos
não últimos usam tons alternativos. Naturezas múltiplas podem produzir cinza.
Não fixar esses RGB como regra para outras versões.

A pintura trata views de classes, não objetos nativos por analogia. Preservar
semântica, posições, multiplicidades e outras preferências não necessárias ao
pedido. Exibir nomes de estereótipos reais em vez de ocultá-los por configuração
de ícones.

## Reparar um projeto existente

```powershell
& '<skill>/scripts/Invoke-OntoumlVpp.ps1' -Action style `
  -VpHome '<VP>' -ProjectPath '<entrada.vpp>' `
  -TargetVpp '<novo-destino.vpp>' -OutputDirectory '<novo-QA-style>'
& '<skill>/scripts/Invoke-OntoumlVpp.ps1' -Action inspect `
  -VpHome '<VP>' -ProjectPath '<novo-destino.vpp>' `
  -OutputDirectory '<novo-QA-reabertura>'
```

Compilar o adaptador atualizado primeiro. `style` não aplica estereótipos novos,
não altera naturezas e não reconstrói classes/relações. Se não houver views
OntoUML reais, interrompe em vez de simular uma correção.

`official-plugin-appearance.json` registra a função chamada e cores obtidas.
O inventário reaberto registra `classViews.fillRGB` e `isOntoUMLDiagram`. Comparar
esses dados e inspecionar as imagens; conferir que IDs e conteúdo semântico
foram preservados. A inspeção não chama a pintura.

## Referência e preferências da interface

Inspecionar o VPP de referência em cópia, com seu hash preservado, antes de
comparar. Não importar classes ou estereótipos de outro domínio para obter sua
aparência. Em versões antigas, um retorno vazio acompanhado de aviso de
conversão não é modelo vazio válido; seguir o procedimento de conversão nativa
em `native-workflow.md`.

Se o usuário quiser também ativar coloração automática para edições futuras na
interface, conferir a preferência do projeto no plugin. O modo `style` persiste
cores/marca no VPP e não regrava silenciosamente configurações do workspace
(`.ontouml.config.json`), que não pertencem ao arquivo e podem conter preferências
de outros projetos. Não confundir preferência global com aparência já salva.

Fonte: [código oficial do plugin](https://github.com/OntoUML/ontouml-vp-plugin),
`SmartColoringUtils`, `DiagramListener`, `ClassEventManager` e `Diagram` da versão
instalada. Revalidar nomes e comportamento se a instalação mudar.
