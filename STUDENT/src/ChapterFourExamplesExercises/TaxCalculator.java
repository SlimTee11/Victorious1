package ChapterFourExamplesExercises;
import java.util.Scanner;
/*determine the tax of individual
tax rate 15%--- earning <= 30,000usd
tax rate 20%---- earning > 30,000usd
for 3 citizens
*/
public class TaxCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("SlimTee Tax Calculator");

        double tax = 0;
        int counter = 1;

        while (counter <= 3) {

            System.out.println("Kindly enter the citizen name" + counter + ": ");
            String name = input.nextLine();

            System.out.println("Kindly enter your Earning: ");
            double earning = input.nextDouble();


            if (earning <= 30_000) {
                double taxRate1 = 15 / 100.0;
                tax = earning * taxRate1;
            } else {
                double taxRate2 = 20 / 100.0;
                tax = earning * taxRate2;
            }
            counter += 1;
            System.out.printf("The name is:%s%n", name);

            System.out.printf("The tax is: USD %.2f%n", tax);

            input.nextLine();
        }
    }
}