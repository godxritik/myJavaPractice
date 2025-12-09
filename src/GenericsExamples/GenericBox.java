package GenericsExamples;

//creating a flexible generic class GenericBox
public class GenericBox <T> {
    private T value;

    public T getValue(){
        return value;
    }

    public void setValue(T value){
        this.value = value;
    }

    public static void main(String[] args) {
        GenericBox<Integer> box = new GenericBox<>(); // creating a type safe box object
        box.setValue(45);
        Integer i = box.getValue();  // no explicit type casting required
        System.out.println(i);
    }

}
