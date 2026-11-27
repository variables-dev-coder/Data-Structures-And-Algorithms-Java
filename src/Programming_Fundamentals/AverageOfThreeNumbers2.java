package Programming_Fundamentals;

import java.util.Scanner;

public class AverageOfThreeNumbers2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Here First Number : ");
        int firstNumber = sc.nextInt();

        System.out.print("Enter Here Second Number : ");
        int secondNumber = sc.nextInt();

        System.out.print("Enter Here Third Number : ");
        int thirdNumber = sc.nextInt();

        System.out.print("Enter Here Third Number : ");

        Double avg = (firstNumber + secondNumber + thirdNumber) / 3.0;

        System.out.println(avg);
    }
}
