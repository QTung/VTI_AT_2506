package Example.BT;

public class B5 {
    public static void main(String[] args) {
        double weight = 452;
        double height = 72;
        double bmi = weight * 0.45359237 / Math.pow(height * 0.0254, 2);
        System.out.println("BMI is: " + bmi);
    }
}
