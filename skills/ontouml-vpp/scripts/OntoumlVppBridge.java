package ontouml.vpp.bridge;

import com.vp.plugin.*;
import com.vp.plugin.model.*;
import com.vp.plugin.diagram.*;
import com.fasterxml.jackson.databind.*;
import it.unibz.inf.ontouml.vp.model.ontouml.Project;
import it.unibz.inf.ontouml.vp.model.ontouml2vp.IProjectLoader;
import it.unibz.inf.ontouml.vp.model.vp2ontouml.Uml2OntoumlTransformer;
import it.unibz.inf.ontouml.vp.utils.StereotypesManager;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

/** Native bridge without domain concepts. Build requires an empty project. */
public final class OntoumlVppBridge implements VPPlugin, VPPluginCommandLineSupport {
    private final ObjectMapper json = new ObjectMapper();
    public void loaded(VPPluginInfo info) {}
    public void unloaded() {}
    private IProject project() { return ApplicationManager.instance().getProjectManager().getProject(); }
    public void invoke(String[] args) {
        try {
            if (args.length == 0) throw new IllegalArgumentException("Expected config.json path");
            JsonNode cfg = json.readTree(Files.readString(Path.of(String.join(" ",args))));
            Path out = Path.of(cfg.get("outputDirectory").asText());
            Files.createDirectories(out);
            String action = cfg.get("action").asText();
            if (action.equals("build")) {
                for (String type : List.of("Class", "Association", "Generalization", "InstanceSpecification", "Package")) {
                    if (project().toAllLevelModelElementArray(type).length != 0)
                        throw new IllegalStateException("Build requires an empty project: found " + type);
                }
                if (project().toDiagramArray().length != 0) throw new IllegalStateException("Existing diagrams");
                Path target = Path.of(cfg.get("targetVpp").asText());
                if (Files.exists(target)) throw new IllegalStateException("Refusing overwrite: " + target);
                StereotypesManager.generate();
                Project spec = json.readValue(Files.readString(Path.of(cfg.get("modelPath").asText())), Project.class);
                project().setName(spec.getFirstName().orElse("OntoUML"));
                IProjectLoader.load(spec, false, false);
                // The loader replaces specification IDs with native IDs.
                for (var cls : spec.getAllClasses()) {
                    IModelElement el = project().getModelElementById(cls.getId());
                    if (el == null) throw new IllegalStateException("Missing classifier " + cls.getId());
                    el.setDocumentation(cls.getFirstDescription().orElse(""));
                    if (el instanceof IClass) {
                        IClass c = (IClass)el;
                        String natures = cls.getRestrictedTo().stream().map(n -> n.name).collect(Collectors.joining(" "));
                        it.unibz.inf.ontouml.vp.model.uml.Class.setRestrictedTo(c, natures);
                        if (cls.getStereotype().isPresent() && !c.hasStereotype(cls.getStereotype().get()))
                            throw new IllegalStateException("Missing stereotype: " + c.getName());
                        for (var p : cls.getAttributes()) {
                            IModelElement attr = c.getAttributeByName(p.getFirstName().orElse(""));
                            if (attr != null) attr.setDocumentation(p.getFirstDescription().orElse(""));
                        }
                    }
                }
                for (var rel : spec.getAllRelations()) {
                    IModelElement el = project().getModelElementById(rel.getId());
                    if (el != null) el.setDocumentation(rel.getFirstDescription().orElse(""));
                }
                for (var pkg : spec.getAllPackages()) {
                    IModelElement el = project().getModelElementById(pkg.getId());
                    if (el != null) el.setDocumentation(pkg.getFirstDescription().orElse(""));
                }
                for (var gs : spec.getAllGeneralizationSets()) {
                    IModelElement el = project().getModelElementById(gs.getId());
                    if (el != null) el.setDocumentation(gs.getFirstDescription().orElse(""));
                }
                for (var diagram : spec.getDiagrams()) {
                    IDiagramUIModel d = project().getDiagramById(diagram.getId());
                    if (d != null) d.setDocumentation(diagram.getFirstDescription().orElse(""));
                }
                for (IModelElement el : project().toAllLevelModelElementArray("Association")) {
                    IAssociation a = (IAssociation)el;
                    ((IAssociationEnd)a.getFromEnd()).setType(a.getFrom());
                    ((IAssociationEnd)a.getToEnd()).setType(a.getTo());
                }
                for (IDiagramUIModel d : project().toDiagramArray()) {
                    for (IDiagramElement v : d.toDiagramElementArray()) {
                        if (v instanceof IShapeUIModel && v.getModelElement() instanceof IClass) {
                            IShapeUIModel shape = (IShapeUIModel)v;
                            shape.setHiddenStereotypeIds(new String[0]);
                            shape.setOverrideAppearanceWithStereotypeIcon(false);
                            shape.setDisplayStereotypeIcon(false);
                        }
                    }
                }
                Files.createDirectories(target.toAbsolutePath().getParent());
                applyPluginAppearance(out,false);
                if (!ApplicationManager.instance().getProjectManager().saveProjectAs(target.toFile()))
                    throw new IllegalStateException("Native save failed");
            } else if (action.equals("style")) {
                Path target=Path.of(cfg.get("targetVpp").asText());
                if(Files.exists(target)) throw new IllegalStateException("Refusing overwrite: "+target);
                applyPluginAppearance(out,true);
                Files.createDirectories(target.toAbsolutePath().getParent());
                if(!ApplicationManager.instance().getProjectManager().saveProjectAs(target.toFile()))
                    throw new IllegalStateException("Native save failed");
            } else if (!action.equals("inspect")) throw new IllegalArgumentException(action);
            audit(out, action);
            System.out.println("ONTOUML_VPP_OK " + action);
        } catch (Exception ex) { ex.printStackTrace(); throw new RuntimeException(ex); }
    }
    private void applyPluginAppearance(Path out,boolean requireViews) throws Exception {
        List<Map<String,Object>> proof=new ArrayList<>();
        for(IDiagramUIModel d:project().toDiagramArray()) {
            boolean hasOntoumlClass=false;
            for(IDiagramElement el:d.toDiagramElementArray()) {
                if(!(el instanceof com.vp.plugin.diagram.shape.IClassUIModel) || !(el.getModelElement() instanceof IClass)) continue;
                IClass cls=(IClass)el.getModelElement();
                if(!it.unibz.inf.ontouml.vp.model.uml.Class.isOntoumlClass(cls)) continue;
                hasOntoumlClass=true;
                var view=(com.vp.plugin.diagram.shape.IClassUIModel)el;
                view.setHiddenStereotypeIds(new String[0]);
                view.setOverrideAppearanceWithStereotypeIcon(false);view.setDisplayStereotypeIcon(false);
                view.setShowStereotypeIconName(IShapeUIModel.SHOW_STEREOTYPE_ICON_NAME_YES);
                it.unibz.inf.ontouml.vp.utils.SmartColoringUtils.paint(view);
                proof.add(Map.of("diagram",d.getName(),"nativeId",cls.getId(),"name",cls.getName(),"fillRGB",view.getFillColor().getColor1().getRGB(),"appliedBy","it.unibz.inf.ontouml.vp.utils.SmartColoringUtils.paint"));
            }
            if(hasOntoumlClass) it.unibz.inf.ontouml.vp.model.uml.Diagram.setOntoumlDiagram(d);
        }
        if(requireViews && proof.isEmpty()) throw new IllegalStateException("No native OntoUML class views found; no appearance repair performed");
        Files.writeString(out.resolve("official-plugin-appearance.json"),json.writerWithDefaultPrettyPrinter().writeValueAsString(proof));
    }
    private Map<String,Object> base(IModelElement el) {
        Map<String,Object> row = new LinkedHashMap<>();
        row.put("id",el.getId()); row.put("type",el.getModelType()); row.put("name",el.getName());
        row.put("parentId",el.getParent()==null?null:el.getParent().getId());
        IStereotype[] stereotypes = el.toStereotypeModelArray();
        row.put("stereotypes",Arrays.stream(stereotypes==null?new IStereotype[0]:stereotypes).map(s -> s.getName()).collect(Collectors.toList()));
        row.put("stereotypeDefinitions",Arrays.stream(stereotypes==null?new IStereotype[0]:stereotypes).map(s->Map.of("id",s.getId(),"name",s.getName())).collect(Collectors.toList()));
        row.put("documentation",el.getDocumentation()); return row;
    }
    private Map<String,Object> end(IAssociationEnd e) {
        Map<String,Object> row = base(e); row.put("typeName",e.getTypeAsString());
        row.put("typeId",e.getTypeAsModel()==null?null:e.getTypeAsModel().getId());
        row.put("multiplicity",e.getMultiplicity()); row.put("aggregation",e.getAggregationKind()); return row;
    }
    private void audit(Path out,String phase) throws Exception {
        Map<String,Object> report = new LinkedHashMap<>();
        report.put("phase",phase); report.put("projectName",project().getName());
        Map<String,Integer> counts = new TreeMap<>();
        for (IModelElement el : project().toAllLevelModelElementArray()) counts.merge(el.getModelType(),1,Integer::sum);
        report.put("modelTypeCounts",counts);
        List<Map<String,Object>> classes = new ArrayList<>();
        for (IModelElement el : project().toAllLevelModelElementArray("Class")) {
            IClass c = (IClass)el; Map<String,Object> row = base(c); row.put("isAbstract",c.isAbstract());
            row.put("restrictedTo",it.unibz.inf.ontouml.vp.model.uml.Class.getRestrictedTo(c));
            List<Map<String,Object>> attrs = new ArrayList<>();
            for (IAttribute a : c.toAttributeArray()) {
                Map<String,Object> r = base(a); r.put("typeName",a.getTypeAsString());
                r.put("typeId",a.getTypeAsModel()==null?null:a.getTypeAsModel().getId());
                r.put("multiplicity",a.getMultiplicity());r.put("isDerived",a.isDerived());r.put("isReadOnly",a.isReadOnly()); attrs.add(r);
            }
            row.put("attributes",attrs); classes.add(row);
        }
        report.put("classes",classes);
        List<Map<String,Object>> associations = new ArrayList<>();
        for (IModelElement el : project().toAllLevelModelElementArray("Association")) {
            IAssociation a = (IAssociation)el; Map<String,Object> row = base(a);
            row.put("fromId",a.getFrom()==null?null:a.getFrom().getId());
            row.put("toId",a.getTo()==null?null:a.getTo().getId());
            row.put("ends",List.of(end((IAssociationEnd)a.getFromEnd()),end((IAssociationEnd)a.getToEnd())));
            associations.add(row);
        }
        report.put("associations",associations);
        List<Map<String,Object>> instances = new ArrayList<>();
        for (IModelElement el : project().toAllLevelModelElementArray("InstanceSpecification")) {
            IInstanceSpecification obj = (IInstanceSpecification)el; Map<String,Object> row = base(obj);
            row.put("classifiers",Arrays.stream(obj.toClassifierArray()).map(x->Map.of("id",x.getId(),"name",x.getName())).collect(Collectors.toList()));
            List<Map<String,Object>> slots = new ArrayList<>();
            for (ISlot s : obj.toSlotArray()==null?new ISlot[0]:obj.toSlotArray()) {
                Map<String,Object> r = base(s); r.put("featureId",s.getFeature()==null?null:s.getFeature().getId());
                r.put("valueCount",s.valueCount());r.put("values",Arrays.stream(s.toValueArray()).map(x->x.getValue()).collect(Collectors.toList())); slots.add(r);
            }
            row.put("slots",slots); instances.add(row);
        }
        report.put("instances",instances);
        List<Map<String,Object>> links=new ArrayList<>();
        for(IModelElement el:project().toAllLevelModelElementArray("Link")) {
            ILink link=(ILink)el;Map<String,Object> row=base(el);
            row.put("fromId",link.getFrom().getId());row.put("toId",link.getTo().getId());
            row.put("classifiers",Arrays.stream(link.toClassifierArray()).map(x->Map.of("id",x.getId(),"name",x.getName())).collect(Collectors.toList()));links.add(row);
        }
        report.put("links",links);
        List<Map<String,Object>> diagrams = new ArrayList<>(); int number = 1;
        for (IDiagramUIModel d : project().toDiagramArray()) {
            Map<String,Object> row = new LinkedHashMap<>(); row.put("id",d.getId()); row.put("name",d.getName());
            row.put("viewCount",d.toDiagramElementArray().length);
            row.put("isOntoUMLDiagram",it.unibz.inf.ontouml.vp.model.uml.Diagram.isOntoUMLDiagram(d));
            List<Map<String,Object>> views=new ArrayList<>();
            for(IDiagramElement el:d.toDiagramElementArray()) if(el instanceof com.vp.plugin.diagram.shape.IClassUIModel && el.getModelElement()!=null) {
                var v=(com.vp.plugin.diagram.shape.IClassUIModel)el;
                views.add(Map.of("nativeId",el.getModelElement().getId(),"name",el.getModelElement().getName(),"fillRGB",v.getFillColor().getColor1().getRGB()));
            }
            row.put("classViews",views);
            String image = String.format("diagram-%02d.png",number++);
            ApplicationManager.instance().getModelConvertionManager().exportDiagramAsImage(d,out.resolve(image).toFile(),
                new ExportDiagramAsImageOption(ExportDiagramAsImageOption.IMAGE_TYPE_PNG));
            row.put("image",image); diagrams.add(row);
        }
        report.put("diagrams",diagrams);
        List<Map<String,Object>> constraints = new ArrayList<>(), noteViews = new ArrayList<>();
        for (IModelElement el : project().toAllLevelModelElementArray("ConstraintElement")) {
            IConstraintElement c = (IConstraintElement)el;
            Map<String,Object> r = base(c);
            r.put("description", c.getDescription());
            r.put("specification", c.getSpecification()==null ? null : c.getSpecification().getValueAsString());
            constraints.add(r);
        }
        for (IDiagramUIModel d : project().toDiagramArray()) {
            for (IDiagramElement el : d.toDiagramElementArray()) {
                if (!(el instanceof IShapeUIModel) || !(el.getModelElement() instanceof INOTE)) continue;
                Map<String,Object> r = base(el.getModelElement());
                r.put("description", el.getModelElement().getDescription());
                r.put("diagramId", d.getId()); r.put("diagramName", d.getName()); r.put("viewId", el.getId());
                r.put("customText", ((IShapeUIModel)el).getCustomText());
                noteViews.add(r);
            }
        }
        report.put("constraints",constraints);
        report.put("noteViews",noteViews);
        report.put("limitation","Native inventory, not full UFO validation. Inspect export for hierarchies and sets. Slot values and classifiers require additional inspection.");
        Files.writeString(out.resolve("native-export.json"),Uml2OntoumlTransformer.transformAndSerialize());
        Files.writeString(out.resolve("native-audit.json"),json.writerWithDefaultPrettyPrinter().writeValueAsString(report));
    }
}
