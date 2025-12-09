package comparatorAndComparable;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CarTesting {
    public static void main(String[] args) {
        Car c1 = new Car("BMW","M4","blue",320);
        Car c2 = new Car("Audi","R8","black",350);
        Car c3 = new Car("Mercedes","SLR","red",330);
        Car c4 = new Car("Bugatti","Chiron","copper",450);

        ArrayList<Car> cars = new ArrayList<Car>();
        cars.add(c1);
        cars.add(c2);
        cars.add(c3);
        cars.add(c4);


        System.out.println("Before Sorting...");
        for(Car c : cars){
            System.out.println(c.getCompany());
        }

        CarSpeedComparator comp = new CarSpeedComparator();

        cars.sort(comp);

        System.out.println("After Sorting...");
        for(Car c : cars){
            System.out.println(c.getCompany() );
        }

    }
}
