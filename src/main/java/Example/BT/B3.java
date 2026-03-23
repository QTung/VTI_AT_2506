package Example.BT;

public class B3 {
    public static void main(String[] args) {
        int minute = 3456789;
        int minutesInYear = 365 * 24 * 60;
        int years = minute / minutesInYear;
        int remainingDays = (minute % minutesInYear) / (24 * 60);
        System.out.println(minute + " minutes is approximately " + years + " years and " + remainingDays + " days.");
    }
}
