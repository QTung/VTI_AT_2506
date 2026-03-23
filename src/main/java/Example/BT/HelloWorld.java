package Example.BT;

public class HelloWorld {
    public static void main(String[] args) {
        int a = -5;
        int b = 8;
        int c = 6;
        int d = a + b * c;
        System.out.println("The result of " + a + " + " + b + " * " + c + " is: " + d);
        int e = 55;
        int f = 9;
        int g = (e+f)%f;
        System.out.println("The result of (" + e + " + " + f + ") % " + f + " is: " + g);
        int h = 20;
        int i = -3;
        int j = 5;
        int k = h + i * j / b;
        System.out.println("The result of " + h + " + " + i + " * " + j + " / " + b + " is: " + k);
        int l = 15;
        int m = 3;
        int n = 2;
        int o = j + l / m * n - b % m;
        System.out.println("The result of " + j + " + " + l + " / " + m + " * " + n + " - " + b + " % " + m + " is: " + o);

    }
}
