package Programming_Fundamentals;

import java.util.Scanner;

public class DivisionNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number : ");
        int firstNumber = sc.nextInt();

        System.out.print("Enter Second Number : ");
        int secondNumber = sc.nextInt();

        int div = firstNumber / secondNumber;

        System.out.println("Division of both two numbers is : " + div);
    }
}
