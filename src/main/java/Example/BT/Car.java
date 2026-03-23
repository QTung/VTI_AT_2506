package Example.BT;

public class Car extends Vehicle {
    private int  seatingCapacity;


    public Car(String brand, int price, int seatingCapacity) {
        super(brand, price);
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }

    @Override
    public void calculateTax() {
        double tax = getPrice() * 0.20;
        System.out.println("Example.BT.Car Tax: " + tax);
    }

}
