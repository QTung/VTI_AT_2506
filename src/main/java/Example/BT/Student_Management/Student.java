package Example.BT.Student_Management;

public class Student {
    int id;
    String name;
    int gpa;
    public Student(int id, String name, int gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGpa() {
        return gpa;
    }

    public void setGpa(int gpa) {
        this.gpa = gpa;
    }

    public void display() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("GPA: " + gpa);
    }
    public String rank(){
        if(gpa >= 8){
            return "Gioi";
        } else if(gpa >= 6.5){
            return "Kha";
        } else if(gpa >= 5){
            return "Trung Binh";
        } else {
            return "Yeu";
        }
    }
}
