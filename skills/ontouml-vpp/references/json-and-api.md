# JSON OntoUML e API

Exemplo completo: `../assets/minimal-project.json`. É o formato do plugin 0.5.3, não JSON de UML genérico.

- Raiz `Project`, `model` do tipo `Package` e `diagrams`. Pacotes têm `contents`.
- Classes possuem estereótipo, `restrictedTo`, propriedades e metapropriedades pertinentes. `Property.propertyType` referencia o classificador pelo ID. Classes JSON `datatype` primitivas viram `DataType` nativo.
- `Relation` contém duas propriedades ordenadas. Cardinalidade da primeira corresponde à ponta fonte; segunda, destino. Conferir orientação na API e imagem.
- Para `Generalization` e `GeneralizationSet`, consultar a gramática da versão instalada, referências de generalização/especialização, `isDisjoint` e `isComplete`. O exemplo não cobre todas as construções.
- Views são separadas dos elementos semânticos: `ClassView`, `RelationView`, `GeneralizationView`. Uma classe pode ter múltiplas views sem ser duplicada.
- IDs únicos para todos os objetos; referências resolvem elementos existentes. `shape` contém retângulos/pontos.
- Não preencher todo `restrictedTo` com `functional-complex`. Natureza, `isAbstract`, `isDerived`, `isExtensional`, `isPowertype` e `order` dependem da análise conceitual.

## Importar

```java
StereotypesManager.generate();
Project spec = mapper.readValue(jsonText, Project.class);
IProjectLoader.load(spec, false, false);
```

O importador **substitui IDs na instância Java `spec` por IDs nativos**. Recuperar elementos por essa instância atualizada. Não reler o JSON original para procurar IDs após importar, nem resolver tudo por nome curto.

Criação direta usa `StereotypesManager.applyStereotype(element, "kind")`, seguido da conferência das propriedades inicializadas pelo plugin. Escolher estereótipo por análise do domínio.

## Reparos observados

```java
((IAssociationEnd)a.getFromEnd()).setType(a.getFrom());
((IAssociationEnd)a.getToEnd()).setType(a.getTo());
it.unibz.inf.ontouml.vp.model.uml.Class.setRestrictedTo(c, natures);
element.setDocumentation(description);
```

Restaurar `restrictedTo` após importar, pois aplicar estereótipo pode sobrescrever a natureza prévia. Restaurar documentação de classes, atributos, pacotes, associações e conjuntos presentes. Não impor restrições novas nesses reparos.

```java
manager.saveProjectAs(new File(target));
Uml2OntoumlTransformer.transformAndSerialize();
ApplicationManager.instance().getModelConvertionManager()
  .exportDiagramAsImage(diagram, pngFile,
    new ExportDiagramAsImageOption(ExportDiagramAsImageOption.IMAGE_TYPE_PNG));
```

## Exemplos e restrições quando solicitados

Objetos nativos usam `IInstanceSpecification`, classificadores `IClass`, `ISlot` com feature apontando ao atributo e valores. Links usam `ILink` com pontas e associação classificadora. Uma nota de exemplo não substitui esses elementos.

O exportador conceitual pode omitir instâncias/links: inspecioná-los na API. O adaptador incluído inventaria classificadores de instâncias/links, slots, features e valores existentes; não cria esses exemplos nem avalia suas regras de domínio. Adaptar a avaliação conforme o pedido.

Uma restrição em documentação não é invariante executado. Declarar validação OCL/Alloy somente se a transformação e os testes foram realmente executados, com limites registrados.
