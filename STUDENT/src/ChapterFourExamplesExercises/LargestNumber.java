package ChapterFourExamplesExercises;
import java.util.Scanner;
public class LargestNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Program to find the highest number");
        int counter = 1;
        int largest = 0;
        int number;

        while (counter <= 10) {
            System.out.println("Enter the number(integer) " + counter + ": ");
            number = input.nextInt();
            counter += 1;

            if (number > largest) {
                largest = number;

            }

        }
            System.out.printf("The largest number: %d%n", largest);



    }
}
