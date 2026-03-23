package Example.BT;

public class Motorbike extends Vehicle {
    private int wheelCount;

    public Motorbike(String brand, int price, int wheelCount) {
        super(brand, price);
        this.wheelCount = wheelCount;
    }

        @Override
            public void displayInfo() {
                super.displayInfo();
                System.out.println("Wheel Count: " + wheelCount);
            }
            @Override
            public void calculateTax() {
                double tax = getPrice() * 0.15;
                System.out.println("Example.BT.Motorbike Tax: " + tax);
            }
}
