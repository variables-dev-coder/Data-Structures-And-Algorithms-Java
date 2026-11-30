package Programming_Fundamentals;

import java.util.Scanner;

public class Fahrenheit_Celsius_userinput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Fahrenheit to Celsius
        System.out.println("Enter Fahrenheit : ");
        double fahrenheit = sc.nextInt();

        double celsius = (fahrenheit - 32) * 5 / 9;
        System.out.println("Celsius : " + celsius);

    }
}
