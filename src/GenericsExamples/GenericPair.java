package GenericsExamples;

public class GenericPair<K,V> {
    private K key;
    private V value;

    public GenericPair(K key, V value){
        this.key = key;
        this.value = value;
    }

    public K getKey(){
        return key;
    }

    public V getValue(){
        return value;
    }

    public static void main(String[] args) {
        GenericPair<Integer,String> pair = new GenericPair<>(1,"Ritik");
        Integer key = pair.getKey();
        String val = pair.getValue();

        System.out.println(key  + " " +  val);
    }

}
