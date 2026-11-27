package Programming_Fundamentals;

public class SwapTwoNumbers {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        System.out.println("Before Swapping");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Swapping logic
        
        int temp = a;
        a = b;
        b = temp;

        System.out.println("Aster Swapping");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
