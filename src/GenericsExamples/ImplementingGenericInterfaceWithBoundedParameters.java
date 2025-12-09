package GenericsExamples;

//here in this scenario we are implementing a GenericInterface in a non-generic class
//the interface we are implementing is extending the Number class for its <T> type parameter so,
//we can only use the Subclasses of the Number class such as Integer, Float, Double,Long etc.
public class ImplementingGenericInterfaceWithBoundedParameters implements GenericInterfaceWithBoundedParameterType<Integer> {
    private Integer item;

    @Override
    public void set(Integer item){
        this.item = item;
    }

    @Override
    public Integer get(){
        return item;
    }

    public static void main(String[] args) {
        ImplementingGenericInterfaceWithBoundedParameters ob = new ImplementingGenericInterfaceWithBoundedParameters();
        ob.set(234);
        System.out.println(ob.get());
    }

}
