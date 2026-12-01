package Programming_Fundamentals;

public class CompoundInterest {

    public static void main(String[] args) {

        double principle_P = 1000;
        double rate_R = 5;
        double time_T = 2;

        double calculateAmount_A = principle_P * Math.pow((1 + rate_R/100), time_T);

        double compoundInterest = calculateAmount_A - principle_P;

        System.out.println("Compound Interest is : " + compoundInterest);
    }
}
