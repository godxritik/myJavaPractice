package GenericsExamples;

public class ImplementingGeneticInterfaceWithType implements GenericInterface<String>{
    private String item;
    @Override
    public void add(String item){
        this.item = item;
    }

    @Override
    public String get(){
        return item;
    }

    public static void main(String[] args) {
        ImplementingGeneticInterfaceWithType ob = new ImplementingGeneticInterfaceWithType();
        ob.add("Hello, Ritik");
        System.out.println(ob.get());
    }

}
