public class Dog {
    String name;
    String breed;
    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }
    @Override
    public String toString() {
        return "Example.BT.Dog{name='" + name + "', breed='" + breed + "'}";
    }

}
public void main(String[] args) {
    Dog dog1 = new Dog("Buddy", "Golden Retriever");
    System.out.println(dog1);
    dog1.setName("Cậu Vàng");
    dog1.setBreed("Chihuahua");
    System.out.println(dog1);

}
