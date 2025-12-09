package GenericsExamples;
import java.util.*;

public class WildCardExample {
    static void printElements(List<?> list){
        for (Object ob: list){
            System.out.print(ob + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,5,66,57,34);
        List<Double> decimals = Arrays.asList(4.5,6.8,9.9,0.2);
        List<String> names = Arrays.asList("Ritik","Pradumn","Sheelam", "Santosh");

//        here we are able to pas the List of any object type because we used <?> wildcard
        printElements(nums);
        printElements(decimals);
        printElements(names);

    }
}
