package ChapterFourExamplesExercises;

import java.util.Scanner;
public class GasMileage {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int totalMiles = 0;
        int totalGallonUsed = 0;
        double totalMPG = 0.000;


        System.out.print("Enter the miles driven per trip or -1 to exit: ");
        int miles = input.nextInt();

        while(miles != -1) {
            System.out.print("Enter the gallons used per trip: ");
            int gallons = input.nextInt();

            double MPG = (double) miles / gallons;
            System.out.printf("%nThe miles per gallon for this trip: %.3f%n", MPG);

            totalMiles = totalMiles + miles;
            totalGallonUsed = totalGallonUsed + gallons;
            totalMPG = (double) totalMiles / totalGallonUsed;
            System.out.printf("%nThe total MPG is: %.3f%n", totalMPG);

            System.out.print("Enter the miles driven per trip or -1 to exit: ");
            miles = input.nextInt();
        }
    }
}

