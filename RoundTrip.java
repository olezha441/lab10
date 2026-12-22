import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class RoundTrip {
    static final Path src = Path.of("src");
    static void generate() throws Exception {
        String uml = Files.readString(Path.of("model.puml"));
        Map<String,String> parents = new HashMap<>(), links = new HashMap<>();
        for (String line : uml.lines().toList()) {
            String[] t = line.split(" ");
            if (line.contains("<|--")) parents.put(t[2],t[0]);
            if (line.contains(" : ")) links.put(t[0]+"."+t[6],String.join(" ",t[1],t[2],t[3]));
        }
        Files.createDirectories(src);
        Matcher classes = Pattern.compile("(abstract )?class (\\w+) \\{([^}]+)}").matcher(uml);
        while (classes.find()) {
            String name = classes.group(2);
            List<String> java = new ArrayList<>();
            java.add("import java.util.*;");
            java.add("import java.time.LocalDate;");
            java.add("");
            java.add("public "+(classes.group(1)==null?"":"abstract ")+"class "+name+
                (parents.containsKey(name)?" extends "+parents.get(name):"")+" {");
            for (String raw : classes.group(3).strip().lines().toList()) {
                String[] parts = raw.trim().split(": ");
                String key = parts[0], type = parts[1];
                if (key.contains("(")) {
                    java.add("    public "+type+" "+key+" {");
                    java.add(key.equals("employeeCount()")?"        return employees.size();":
                        "        throw new UnsupportedOperationException();");
                    java.add("    }");
                } else {
                    String meta = links.get(name+"."+key);
                    if (meta!=null) java.add("    // uml "+meta);
                    String init = type.startsWith("List<")?" = new ArrayList<>()":
                        type.startsWith("Map<")?" = new HashMap<>()":"";
                    java.add("    public "+type+" "+key+init+";");
                }
            }
            java.add("}");
            Files.write(src.resolve(name+".java"),java);
        }
    }
    static void reverse() throws Exception {
        List<String> model = new ArrayList<>(List.of("@startuml")), links = new ArrayList<>();
        try (var files = Files.list(src)) {
            for (Path file : files.filter(p->p.toString().endsWith(".java")).sorted().toList()) {
                String name = file.getFileName().toString().replace(".java","");
                String meta = null;
                for (String raw : Files.readAllLines(file)) {
                    String line = raw.trim();
                    if (line.startsWith("// uml ")) meta = line.substring(7);
                    if (!line.startsWith("public ")) continue;
                    String decl = line.substring(7);
                    if (decl.contains("class ")) {
                        String[] head = decl.replace(" {","").split(" extends ");
                        model.add(head[0]+" {");
                        if (head.length>1) links.add(head[1]+" <|-- "+name);
                    } else if (decl.endsWith(" {")) {
                        int space = decl.indexOf(' ');
                        model.add(" "+decl.substring(space+1,decl.length()-2)+": "+decl.substring(0,space));
                    } else {
                        String field = decl.split(" = ")[0].replace(";","");
                        int space = field.lastIndexOf(' ');
                        String type = field.substring(0,space), role = field.substring(space+1);
                        model.add(" "+role+": "+type);
                        if (meta!=null) {
                            String target = type.substring(type.indexOf('<')+1).split("[,>]")[0];
                            links.add(name+" "+meta+" "+target+" : "+role);
                            meta = null;
                        }
                    }
                }
                model.add("}");
            }
        }
        model.addAll(links);
        model.add("@enduml");
        Files.write(Path.of("reverse.puml"),model);
    }
    public static void main(String[] args) throws Exception {
        switch (args[0]) {
            case "generate" -> generate();
            case "reverse" -> reverse();
            default -> throw new IllegalArgumentException("generate or reverse");
        }
        System.out.println(args[0]+" OK");
    }
}
