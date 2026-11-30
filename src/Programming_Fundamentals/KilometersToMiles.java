package Programming_Fundamentals;

import java.util.Scanner;

public class KilometersToMiles {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Kilometers to Miles
        System.out.print("Enter kilometers: ");
        double km = sc.nextDouble();

        double miles = km * 0.621371;

        System.out.println("Miles: " + miles);


        // Miles to Kilometers
        System.out.print("Enter miles: ");
        double m = sc.nextDouble();

        double kilometers = m * 1.60934;

        System.out.println("Kilometers: " + kilometers);

        sc.close();
    }
}
