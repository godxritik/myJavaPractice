package GenericsExamples;

public class Box {
    private Object value;

    public Object getValue(){
        return value;
    }

    public void setValue(Object value){
        this.value = value;
    }

    public static void main(String[] args) {
        Box ex = new Box();

        ex.setValue(23);
        String str = (String) ex.getValue();    //throws ClassCastException
        System.out.println(str);
    }

}
