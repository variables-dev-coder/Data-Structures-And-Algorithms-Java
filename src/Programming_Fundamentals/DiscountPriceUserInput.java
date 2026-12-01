package Programming_Fundamentals;

import java.util.Scanner;

public class DiscountPriceUserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Printed Price : ");
        double printedPrice = sc.nextDouble();

        System.out.print("Enter Discount Rate : ");
        double discountRate = sc.nextDouble();

        double calculateDiscount = (printedPrice * discountRate) / 100;

        double finalPrice = printedPrice - discountRate;

        System.out.println("Final price is : " + finalPrice);
    }
}
