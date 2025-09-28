package ChapterFourExamplesExercises;

import java.util.Scanner;
public class CreditLimitCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter customers account number: ");
        int accountNumber = input.nextInt();
        System.out.print("Enter customers account balance at the beginning of the month: ");
        int balance = input.nextInt();
        System.out.print("Enter the total item charged by the customer this month: ");
        int charges = input.nextInt();
        System.out.print("Enter the total credits applied to customer's account this month: ");
        int credits = input.nextInt();
        System.out.print("Enter the allowed credit limit: ");
        int creditLimit = input.nextInt();

        int newBalance = (balance + charges) - credits;

        System.out.printf("%nAccount number: %d%n New Balance: %d%n", accountNumber, newBalance);

        if (newBalance > creditLimit) {
            System.out.println("Credit limit exceeded");
        } else {
            System.out.println("Credit limit is not exceeded");

        }
    }
}