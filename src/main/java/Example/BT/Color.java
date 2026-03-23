package Example.BT;

import java.util.ArrayList;
import java.util.List;

public class Color {
    public static void main(String[] args) {
        List<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        colors.add("Black");

        System.out.println("Colors (as list): " + colors);

        System.out.println("Colors :");
        for (String c : colors) {
            System.out.println("- " + c);
        }
        colors.addFirst("Purple");
        System.out.println("Colors : " + colors);
        int index = 2;
        colors.set(index, "Pink");
        System.out.println("Colors : " + colors);
        colors.remove(index);
        System.out.println("Colors : " + colors);

        String target = "Black";
        if (colors.contains(target)) {
            System.out.println(target + " is in the list.");
        } else {
            System.out.println(target + " is not in the list.");
        }
    }
}
