public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double area() {
        return width * height;
    }

     @Override
     public String toString() {
         return "Example.BT.Rectangle{width=" + width + ", height=" + height + "}";
     }

     public void area (double width, double height) {
         System.out.println("Area of rectangle: " + (width * height));
     }

     public void perimeter (double width, double height) {
         System.out.println("Perimeter of rectangle: " + (2 * (width + height)));
     }
}

void main() {
    Rectangle rect1 = new Rectangle(5.0, 3.0);
    System.out.println(rect1);
    System.out.println("Area: " + rect1.area());
    rect1.area(5.0, 3.0);
    rect1.perimeter(5.0, 3.0);
}
