package Example.BT;

public class Runner {
    public static void main(String[] args) {
//        Example.BT.Person person = new Example.BT.Person("Alice", 30);
//        System.out.println(person.getName());
//        System.out.println(person.getAge());
//        Example.BT.Person person2 = new Example.BT.Person("Bob", 25);
//        System.out.println(person2.getName());
//        System.out.println(person2.getAge());
        Car car = new Car("Toyota", 20000, 4);
        car.displayInfo();
        car.calculateTax();

        Motorbike motorbike = new Motorbike("Honda", 15000, 2);
        motorbike.displayInfo();
        motorbike.calculateTax();
    }
}