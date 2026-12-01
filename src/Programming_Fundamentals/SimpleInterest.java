package Programming_Fundamentals;

public class SimpleInterest {

    public static void main(String[] args) {

        double principle = 10000;
        double rate = 5;
        double time = 2;

        double simpleInterest = (principle * rate * time) / 100;

        System.out.println("Simple Interest is : " + simpleInterest);
    }
}
