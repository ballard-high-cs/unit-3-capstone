import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;

public class CompetencyRunner {
    static final String[] names = {"Create compilable classes", "Declare typed instance variables", "Implement object composition", "Apply encapsulation", "Implement overloaded constructors", "Implement getters", "Implement setters", "Use this meaningfully", "Maintain a static creation counter", "Create and use a tester", "Explain a personal or humorous design"};
    static final String[] status = new String[names.length], feedback = new String[names.length];
    static void mark(int i, boolean ok, String message) { status[i-1]=ok?"MASTERED":"NOT_YET"; feedback[i-1]=message; }
    static void review(int i,String message){status[i-1]="REVIEW";feedback[i-1]=message;}
    interface Check { void run() throws Exception; }
    static void check(int i, Check c){try{c.run();mark(i,true,"Automated checks passed.");}catch(Throwable e){mark(i,false,e instanceof InvocationTargetException?"Student code threw: "+e.getCause():String.valueOf(e.getMessage()));}}
    static void require(boolean ok,String message){if(!ok)throw new IllegalArgumentException(message);}
    static boolean instance(Field f){return !Modifier.isStatic(f.getModifiers())&&!f.isSynthetic();}
    static String cap(String s){return Character.toUpperCase(s.charAt(0))+s.substring(1);}
    static Method getter(Class<?> c, Field f)throws Exception{
        Method m; try{m=c.getMethod("get"+cap(f.getName()));}catch(NoSuchMethodException e){if(f.getType()!=boolean.class)throw e;m=c.getMethod("is"+cap(f.getName()));}
        require(!Modifier.isStatic(m.getModifiers())&&m.getReturnType()==f.getType(),"Incorrect getter for "+f.getName());return m;
    }
    static Method setter(Class<?> c,Field f)throws Exception{Method m=c.getMethod("set"+cap(f.getName()),f.getType());require(!Modifier.isStatic(m.getModifiers())&&m.getReturnType()==void.class,"Incorrect setter for "+f.getName());return m;}
    static Object sample(Class<?> t,int n,Class<?> secondary)throws Exception{
        if(t==int.class)return 17+n;if(t==double.class)return 12.5+n;if(t==boolean.class)return n%2==0;if(t==String.class)return "Sample "+n;
        if(t==secondary)return secondary.getConstructor().newInstance();
        if(t==long.class)return 17L+n;if(t==float.class)return 2.5f+n;if(t==short.class)return (short)(3+n);if(t==byte.class)return (byte)(3+n);if(t==char.class)return (char)('a'+n%20);
        if(t.isArray())return Array.newInstance(t.getComponentType(),n%3+1);
        throw new IllegalArgumentException("Unsupported additional field type: "+t.getName()+". Ask your teacher.");
    }
    static boolean same(Class<?> t,Object a,Object b){return t.isPrimitive()||t==String.class?Objects.equals(a,b):a==b;}
    static Object[] args(Class<?>[] types,Class<?> secondary,int n)throws Exception{Object[] a=new Object[types.length];for(int i=0;i<a.length;i++)a[i]=sample(types[i],n+i,secondary);return a;}
    static String prop(Properties p,String key){String s=p.getProperty(key,"").trim();require(s.matches("[A-Za-z_$][A-Za-z0-9_$]*"),"Set a valid "+key+" in project.properties");return s;}
    static String json(String s){StringBuilder b=new StringBuilder("\"");for(char c:s.toCharArray()){switch(c){case '"'->b.append("\\\"");case '\\'->b.append("\\\\");case '\n'->b.append("\\n");case '\r'->b.append("\\r");case '\t'->b.append("\\t");default->{if(c<32)b.append(String.format("\\u%04x",(int)c));else b.append(c);}}}return b.append('"').toString();}
    static void report()throws Exception{
        StringBuilder md=new StringBuilder("# Unit 3 Capstone — Competency report\n\n| ID | Competency | Status | Feedback |\n|---|---|---|---|\n");
        StringBuilder j=new StringBuilder("{\n  \"schemaVersion\": 1,\n  \"assignment\": \"Unit3Capstone\",\n  \"repository\": "+json(System.getenv().getOrDefault("GITHUB_REPOSITORY","local"))+",\n  \"commit\": "+json(System.getenv().getOrDefault("GITHUB_SHA","local"))+",\n  \"runId\": "+json(System.getenv().getOrDefault("GITHUB_RUN_ID","local"))+",\n  \"timestamp\": "+json(java.time.Instant.now().toString())+",\n  \"competencies\": [\n");
        boolean failed=false;for(int i=0;i<names.length;i++){String id=String.format("U3-%02d",i+1);md.append("| ").append(id).append(" | ").append(names[i]).append(" | ").append(status[i]).append(" | ").append(feedback[i].replace("|","&#124;").replace('\n',' ').replace('\r',' ')).append(" |\n");j.append(i==0?"":" ,\n").append("    {\"id\": ").append(json(id)).append(", \"name\": ").append(json(names[i])).append(", \"status\": ").append(json(status[i])).append(", \"feedback\": ").append(json(feedback[i])).append("}");if(status[i].equals("NOT_YET")||status[i].equals("BLOCKED"))failed=true;}
        j.append("\n  ]\n}\n");md.append("\nMASTERED = sampled automated checks passed; REVIEW = teacher confirmation needed; BLOCKED = prerequisite missing.\n");Files.writeString(Path.of("reports/summary.md"),md);Files.writeString(Path.of("reports/competency-report.json"),j);System.out.println(md);if(failed)System.exit(1);
    }
    public static void main(String[] argv)throws Exception{
        Arrays.fill(status,"BLOCKED");Arrays.fill(feedback,"Requires compilable classes and valid project configuration.");review(8,"Teacher checks meaningful use in constructors.");review(11,"Teacher reviews DESIGN.md and student explanation.");
        if(!Boolean.parseBoolean(argv[0])){mark(1,false,"Compilation failed; see compile.log.");report();return;}
        try{assess();}catch(Throwable e){mark(1,false,"Could not load project: "+e.getMessage());}report();
    }
    static void assess()throws Exception{
        Properties p=new Properties();try(var in=Files.newInputStream(Path.of("project.properties"))){p.load(in);}
        String pn=prop(p,"primary"),sn=prop(p,"secondary"),tn=prop(p,"tester");require(Set.of(pn,sn,tn).size()==3,"Use three distinct class names.");
        Class<?> c=Class.forName(pn,false,CompetencyRunner.class.getClassLoader()),s=Class.forName(sn,false,CompetencyRunner.class.getClassLoader()),t=Class.forName(tn,false,CompetencyRunner.class.getClassLoader());
        for(String n:List.of(pn,sn,tn))require(Files.isRegularFile(Path.of("src",n+".java")),"Missing src/"+n+".java");mark(1,true,"All three named classes compile.");
        Field[] fs=Arrays.stream(c.getDeclaredFields()).filter(CompetencyRunner::instance).toArray(Field[]::new);for(Field f:fs)f.setAccessible(true);
        check(2,()->{for(Class<?> type:List.of(int.class,String.class,boolean.class,double.class))require(Arrays.stream(fs).anyMatch(f->f.getType()==type),"Missing instance field of type "+type.getSimpleName());});
        check(3,()->{require(Arrays.stream(fs).anyMatch(f->f.getType()==s),"Missing field of type "+sn);require(Arrays.stream(s.getDeclaredFields()).anyMatch(CompetencyRunner::instance),"Secondary class needs an instance field.");s.getConstructor();});
        check(4,()->{for(Field f:fs)require(Modifier.isPrivate(f.getModifiers())&&!Modifier.isFinal(f.getModifiers()),"Field must be private and mutable: "+f.getName());});
        boolean[] initialZero={false}; try { Field f=c.getDeclaredField(prop(p,"counter")); f.setAccessible(true); initialZero[0]=f.getInt(null)==0; } catch(Exception ignored) {}
        check(5,()->{String[] order=p.getProperty("fields","").trim().split("\\s*,\\s*");require(order.length==fs.length&&new HashSet<>(Arrays.asList(order)).size()==fs.length,"List each instance field exactly once in project.properties.");Field[] ordered=new Field[order.length];for(int i=0;i<order.length;i++){ordered[i]=c.getDeclaredField(order[i]);require(instance(ordered[i]),"Not an instance field: "+order[i]);ordered[i].setAccessible(true);}Class<?>[] types=Arrays.stream(ordered).map(Field::getType).toArray(Class<?>[]::new);require(c.getDeclaredConstructors().length==3&&c.getConstructors().length==3,"Exactly three public constructors required.");c.getConstructor().newInstance();Constructor<?> all=c.getConstructor(types);for(int n=0;n<2;n++){Object[] a=args(types,s,n);Object o=all.newInstance(a);for(int i=0;i<a.length;i++)require(same(types[i],a[i],ordered[i].get(o)),"All-fields constructor does not initialize "+order[i]);}for(Constructor<?> k:c.getConstructors())if(k.getParameterCount()!=0&&!k.equals(all))k.newInstance(args(k.getParameterTypes(),s,2));});
        check(6,()->{Object o=c.getConstructor().newInstance();for(Field f:fs){Method m=getter(c,f);for(int n=0;n<2;n++){Object a=sample(f.getType(),n,s);f.set(o,a);require(same(f.getType(),a,m.invoke(o)),"Getter returned incorrect value for "+f.getName());}}});
        check(7,()->{Object o=c.getConstructor().newInstance();for(Field f:fs){Method m=setter(c,f);for(int n=0;n<2;n++){Object a=sample(f.getType(),n,s);m.invoke(o,a);require(same(f.getType(),a,f.get(o)),"Setter failed to update "+f.getName());}}});
        check(9,()->{require(initialZero[0],"Creation counter must start at zero.");Field counter=c.getDeclaredField(prop(p,"counter"));int mod=counter.getModifiers();require(counter.getType()==int.class&&Modifier.isStatic(mod)&&Modifier.isPrivate(mod),"Counter must be private static int.");counter.setAccessible(true);int before=counter.getInt(null);s.getConstructor().newInstance();require(counter.getInt(null)==before,"Secondary object changed primary counter.");require(c.getConstructors().length==3,"Three public constructors needed to verify counter.");for(Constructor<?> k:c.getConstructors()){for(int n=0;n<2;n++){before=counter.getInt(null);k.newInstance(args(k.getParameterTypes(),s,n));require(counter.getInt(null)==before+1,"Counter must increment once for constructor "+k);}}});
        check(10,()->{Method m=t.getMethod("main",String[].class);require(Modifier.isStatic(m.getModifiers())&&m.getReturnType()==void.class,"Tester requires public static void main(String[] args).");});
        String source=Files.readString(Path.of("src",pn+".java"));review(8,source.matches("(?s).*\\bthis\\b.*")?"Source contains this; teacher confirms meaningful constructor use.":"No this token found; review constructors.");
        if(status[4].equals("MASTERED"))feedback[4]+=" Teacher reviews defaults and third constructor purpose.";if(status[9].equals("MASTERED"))feedback[9]+=" Teacher reviews tester execution and coverage.";
    }
}
