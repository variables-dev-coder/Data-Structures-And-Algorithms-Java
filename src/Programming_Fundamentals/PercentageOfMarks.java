package Programming_Fundamentals;

public class PercentageOfMarks {

    public static void main(String[] args) {

        double java_m1 = 85;
        double sql_m2 = 90;
        double maths_m3 = 80;
        double english_m4 = 70;
        double science_m5 = 75;

        double totalMarks = java_m1 + sql_m2 + maths_m3 + english_m4 + science_m5;

        double percentageOfMarks = (totalMarks / 500 ) * 100;

        System.out.println(percentageOfMarks);
    }
}
