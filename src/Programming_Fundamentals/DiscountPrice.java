package Programming_Fundamentals;

public class DiscountPrice {

    public static void main(String[] args) {

        double printedPrice = 100;
        double discountRate = 10;

        double discount = (printedPrice * discountRate) / 100;

        double finalPrice = printedPrice - discount;

        System.out.println("After discount price is : " + finalPrice);

    }
}
