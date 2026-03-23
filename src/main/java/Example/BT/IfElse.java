package Example.BT;

import java.util.Random;

public class IfElse{
    public static void main(String[] args) {
//        int a = 35;
//        if (a > 0) {
//            System.out.println(a + " is a positive number.");
//        } else if (a < 0) {
//            System.out.println(a + " is a negative number.");
//        } else {
//            System.out.println(a + " is zero.");
//        }

//        int a =25;
//        int b = 78;
//        int c = 87;
//        int largest;
//        if (a >= b && a >= c) {
//            largest = a;
//        } else if (b >= a && b >= c) {
//            largest = b;
//        } else {
//            largest = c;
//        }
//        System.out.println("The largest number is: " + largest);

//        int year = 2025;
//        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
//            System.out.println(year + " là năm nhuận.");
//        } else {
//            System.out.println(year + " không phải là năm nhuận.");
//        }
//        int month = 2;
//        switch (month) {
//            case 1:
//                System.out.println("January");
//                break;
//            case 2:
//                System.out.println("February");
//                break;
//            case 3:
//                System.out.println("March");
//                break;
//            case 4:
//                System.out.println("April");
//                break;
//            case 5:
//                System.out.println("May");
//                break;
//            case 6:
//                System.out.println("June");
//                break;
//            case 7:
//                System.out.println("July");
//                break;
//            case 8:
//                System.out.println("August");
//                break;
//            case 9:
//                System.out.println("September");
//                break;
//            case 10:
//                System.out.println("October");
//                break;
//            case 11:
//                System.out.println("November");
//                break;
//            case 12:
//                System.out.println("December");
//                break;
//            default:
//                System.out.println("Invalid month number.");
//                break;
//        }
//        int i = 5;
//        for(int j = 1; j <= 10; j++) {
//            System.out.println(i + " x " + j + " = " + (i * j));
//        }
//        int i = 10;
//        int tong = 0;
//        for (int j=1; j<=i; j++) {
//            if (j % 2 != 0 ) {
//                tong += j;
//                System.out.println(j);
//            }
//        }
//        System.out.println("Tổng các số lẻ từ 1 đến " + i + " là: " + tong);
//        int i = 10;
//        int j = 1;
//        int tong = 0;
//        while (j < i){
//            if (j % 2 != 0 ) {
//                tong += j;
//                System.out.println(j);
//            }
//            j++;
//        }
//        System.out.println("Tổng các số lẻ từ 1 đến " + i + " là: " + tong);
        int luckyNumber = (int)(Math.random() * 99) + 1;
        Random rd = new Random();
        int i = rd.nextInt(99) + 1;
        do {
            if (i == luckyNumber) {
                System.out.println("Congratulations! You guessed the lucky number: " + luckyNumber);
                break;
            } else if (i < luckyNumber) {
                System.out.println("Your guess is too low. Try again.");
            } else {
                System.out.println("Your guess is too high. Try again.");
            }
            i = rd.nextInt(99) + 1;
        }while (i != luckyNumber);
    }
}
