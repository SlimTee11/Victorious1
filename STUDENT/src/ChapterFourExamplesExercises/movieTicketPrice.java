package ChapterFourExamplesExercises;

import java.util.Scanner;
public class movieTicketPrice{
    public static void main(String[] arg){
        System.out.println("Esteemed Customer, welcome to SlimTee Store");
        System.out.println("Kindly enter your age: ");
        Scanner scanner = new Scanner(System.in);
        int customerAge = scanner.nextInt();
        System.out.println("What time is the movie? (please enter in 24-hour format, e.g., 14 for 2pm): ");
        int movieTime = scanner.nextInt();

        double standardTicketPrice = 10_000;
        double newTicketPrice = standardTicketPrice;

        boolean isChildren = customerAge < 12;
        if (isChildren) {
            double childrenDiscount = 40/100.0;
            double childrenTicketPrice = childrenDiscount * standardTicketPrice;
            newTicketPrice = childrenTicketPrice;
        }
        boolean isSenior = customerAge >= 65;
        if (isSenior) {
            double seniorDiscount = 40/100.0;
            double fortyPercent = seniorDiscount * standardTicketPrice;
            double seniorTicketPrice = standardTicketPrice - fortyPercent;
            newTicketPrice = seniorTicketPrice;
        }
    boolean isMatinee = movieTime < 17;
        if (isMatinee) {
            double matineeDiscount = 20/100.0;
            double matineeTicketprice = matineeDiscount * standardTicketPrice;
            newTicketPrice -= matineeTicketprice;
        }
        System.out.println("Your ticket price is: #" +newTicketPrice);
    }
}
