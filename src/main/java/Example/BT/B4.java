package Example.BT;

public class B4 {
    public static void main(String[] args) {
        int distance = 2500;
        int hour = 5;
        int minute = 56;
        int second = 23;
        System.out.println("Speed in meters/second: "+ (double)distance / (hour * 3600 + minute * 60 + second));
        System.out.println("Speed in km/h: "+ (double)distance / 1000 / ((hour * 3600 + minute * 60 + second) / 3600.0));
        System.out.println("Speed in miles/h: "+ (double)distance / 1609.344 / ((hour * 3600 + minute * 60 + second) / 3600.0));
    }
}
