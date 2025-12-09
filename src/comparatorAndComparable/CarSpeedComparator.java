package comparatorAndComparable;

import java.util.Comparator;

public class CarSpeedComparator implements Comparator<Car> {
    @Override
    public int compare(Car o1, Car o2) {
        return o2.getTopSpeed() - o1.getTopSpeed();
    }
}
