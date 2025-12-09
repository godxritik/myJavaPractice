package ExampleClass;

public class VariableArguments {
    public static void main(String[] args) {
        int res = Sum(3,5,634,26,7);
        System.out.println(res);
    }


    //this method takes variable number of arguments.
    //we can pass as many integers, we want
    public static int Sum(int ...arr){
        int sum = 0;
        for(int i : arr){
            sum+=i;
        }
        return sum;
    }

}
