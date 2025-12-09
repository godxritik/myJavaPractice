package GenericsExamples;

// here we are implementing the Pair interface with generic type in a Generic class


public class KeyValuePair<K,V> implements Pair<K,V> {
    private K key;
    private V value;

    public KeyValuePair(K key, V value){
        this.key = key;
        this.value = value;
    }

    @Override
    public K getKey(){
        return key;
    }

    @Override
    public V getValue(){
        return value;
    }

    public static void main(String[] args) {
        KeyValuePair<String ,String > pair = new KeyValuePair<>("City","Mathura");
        System.out.println(pair.getKey() + " : " + pair.getValue());

    }

}
