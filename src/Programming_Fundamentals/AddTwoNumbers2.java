package Programming_Fundamentals;

import java.util.Scanner;

public class AddTwoNumbers2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number: ");
        int firstNumber = sc.nextInt();

        System.out.println("Enter Second Number: ");
        int secondNumber = sc.nextInt();

        int sum = firstNumber + secondNumber;

        System.out.println("Adition of Two Number is : " + sum);

        sc.close();

    }
}
