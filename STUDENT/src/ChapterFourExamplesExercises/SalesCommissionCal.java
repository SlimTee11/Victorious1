package ChapterFourExamplesExercises;
import java.util.Scanner;
public class SalesCommissionCal {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("SlimTee Sales commission Calculator");
        double cakePrice = 239.99;
        double parfaitPrice = 129.75;
        double iceCreamPrice = 99.95;
        double cookiesPrice = 350.89;

        System.out.println("kindly enter the numbers of Cake sold by this salesperson this week");
        double noOfCakeSold = input.nextInt();


        System.out.println("kindly enter the numbers of Parfait sold by this salesperson this week");
        double noOfParfaitSold = input.nextInt();


        System.out.println("kindly enter the numbers of IceCream sold by this salesperson this week");
        double noOfIceCreamSold = input.nextInt();
        System.out.println("kindly enter the numbers of Cookies sold by this salesperson this week");
        double noOfCookiesSold = input.nextInt();

        double priceOfCakeSold = noOfCakeSold * cakePrice;
        double priceOfParfaitSold = noOfParfaitSold * parfaitPrice;
        double priceOfIceCreamSold = noOfIceCreamSold * iceCreamPrice;
        double priceOfCookiesSold = noOfCookiesSold * cookiesPrice;

        double grossSales = priceOfCakeSold + priceOfCookiesSold + priceOfIceCreamSold + priceOfParfaitSold;
        System.out.printf("The salesperson gross sales is: $%.2f%n", grossSales);
        double grossSalesDiscount = 9 / 100.0;
        double discountGrossSales = grossSales * grossSalesDiscount;
        System.out.printf("The salesperson gross sales discount is: $%.2f%n", discountGrossSales);

        double salespersonWages = 200 + discountGrossSales;

        System.out.printf("The salesperson wages is: $%.2f%n", salespersonWages);
    }
}
