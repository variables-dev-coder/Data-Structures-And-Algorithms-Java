package Programming_Fundamentals;

public class ProfitLoss {

    public static void main(String[] args) {

        double costPrice = 40000;
        double sellingPrice = 45000;

        if (sellingPrice > costPrice) {

            double profit = sellingPrice - costPrice;
            System.out.println("Profit: " + profit);

        } else if (costPrice > sellingPrice) {

            double loss = costPrice - sellingPrice;
            System.out.println("Loss: " + loss);

        } else {

            System.out.println("No Profit, No Loss");
        }
    }
}

