package ExampleClass;

public class Test {
    public static void main(String[] args) {
        Car car1 = new Car();

        car1.color = "red";
        car1.brand = "mercecdes";
        car1.model = "SLR";
        car1.year = 2025;
        car1.speed = 120;

        System.out.println(car1.speed);
        car1.accelerate();
        car1.accelerate();
        System.out.println(car1.speed);

        car1.brake();
        System.out.println(car1.speed);

    }
}
