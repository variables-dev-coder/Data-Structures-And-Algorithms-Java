package Programming_Fundamentals;

import java.util.Scanner;

public class KilometerConverter_UserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double kilometers = sc.nextDouble();

        double meters = kilometers * 1000;

        double centimeters = kilometers * 100000;

        System.out.println("Meters: " + meters);
        System.out.println("Centimeters: " + centimeters);

        sc.close();
    }
}
