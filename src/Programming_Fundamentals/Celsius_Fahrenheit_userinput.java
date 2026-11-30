package Programming_Fundamentals;

import java.util.Scanner;

public class Celsius_Fahrenheit_userinput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //  Celsius to Fahrenheit
        System.out.println("Enter Celsius : ");
        double celsius = sc.nextInt();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Fahrenheit : " + fahrenheit);

        sc.close();
    }
}
