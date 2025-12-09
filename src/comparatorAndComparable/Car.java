package comparatorAndComparable;

public class Car implements Comparable<Car> {
    private String company;
    private String model;
    private String color;
    private int topSpeed;


    public Car(String company, String model, String color, int topSpeed) {
        this.model = model;
        this.company = company;
        this.color = color;
        this.topSpeed = topSpeed;
    }

    @Override
    public int compareTo(Car other) {
        return other.topSpeed - this.topSpeed;
    }


    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(int topSpeed) {
        this.topSpeed = topSpeed;
    }
}
