package Programming_Fundamentals;



import java.util.Scanner;

public class AverageOfN_NumberUserInput2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int n = sc.nextInt();

        double sum = 0;

        for (int i = 1; i <= n; i++) {

            System.out.print("Enter number " + i + ": ");
            double number = sc.nextDouble();

            sum = sum + number;
        }

        double average = sum / n;

        System.out.println("Average: " + average);

        sc.close();
    }
}

