package Programming_Fundamentals;

import java.util.Scanner;

public class SimpleInterestUserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal(P) : ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate(R) : ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time Period(T) : ");
        double time = sc.nextDouble();

        double simpleInterest = (principal * rate * time) / 100;

        System.out.println("Simple Interest : " + simpleInterest);

        sc.close();
    }
}
