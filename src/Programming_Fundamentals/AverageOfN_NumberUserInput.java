package Programming_Fundamentals;

import java.util.Scanner;

public class AverageOfN_NumberUserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number n1 : ");
        double number1 = sc.nextDouble();

        System.out.print("Enter Number n2 : ");
        double number2 = sc.nextDouble();

        System.out.print("Enter Number n3 :");
        double number3 = sc.nextDouble();

        System.out.print("Enter Number n4 :");
        double number4 = sc.nextDouble();

        System.out.print("Enter Number n5 :");
        double number5 = sc.nextDouble();

        double totalOfAllNumbers = number1 + number2 + number3 + number4 + number5;

        double averageOfAllNumbers = totalOfAllNumbers/5;

        System.out.println(averageOfAllNumbers);
    }
}
