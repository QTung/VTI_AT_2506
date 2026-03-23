package Example.BT;

public class Vehicle {
    private String brand;
    private double price;

    public Vehicle(String brand, int price) {
        this.brand = brand;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
    }

    public void calculateTax() {
        double tax = price * 0.1;
        System.out.println("Tax: " + tax);
    }
}
