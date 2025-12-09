package GenericsExamples;

public class ImplementingGenericInterfaceGenerically <T> implements GenericInterface<T> {
    private T item;

    @Override
    public T get(){
        return item;
    }

    @Override
    public void add(T item){
        this.item = item;
    }

    public static void main(String[] args) {
        ImplementingGenericInterfaceGenerically<Integer> ob = new ImplementingGenericInterfaceGenerically<>();
        ob.add(555);
        System.out.println(ob.get());
    }

}
