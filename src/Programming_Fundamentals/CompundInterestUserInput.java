package Programming_Fundamentals;

import java.util.Scanner;

public class CompundInterestUserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal (P) : ");
        double principle = sc.nextDouble();

        System.out.print("Enter Rate (R) : ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time Period : ");
        double time = sc.nextDouble();

        double calculateTotalAmount = principle * Math.pow((1 + rate/100), time);

        double compoundInterest = calculateTotalAmount - principle;

        System.out.println("Compound interest is : " + compoundInterest);

        sc.close();
    }
}
