package testing.random;

public class Test {
    public static void main(String[] args) {
        short a = 24;
//        a = a +1;
//          a+=1;
        System.out.println(a);

        System.out.println(sum(34,56,3,63,63,62,68,54,88));
    }

    public static  int sum(int ...arr){
        int sum=0;
         for(int i : arr){
             sum +=i;
         }
         return sum;
    }

}
