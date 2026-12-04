package Programming_Fundamentals;


public class AreaAndCircumferenceOfCircle {

    public static void main(String[] args) {

        double radius = 7;

        double area = Math.PI * radius * radius;

        double circumference = 2 * Math.PI * radius;

        System.out.println("Area: " + area);
        System.out.println("Circumference: " + circumference);
    }
}

