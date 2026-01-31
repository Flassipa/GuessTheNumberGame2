import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int number;
        int userNumber = 0;
        int attempts = 0;

        number = random.nextInt(1,101);

        // For testing only
        //System.out.println(number);

         while (userNumber != number){
             attempts++;
             System.out.print("Write your guess of a number between 1 and 100: ");
             userNumber = Integer.parseInt(scanner.nextLine());

             if (userNumber == number){
                 System.out.println("Congratulations, you guessed correctly!");
             } else if (userNumber > number){
                 System.out.println("Your number is higher.");
             } else {
                 System.out.println("Your number is lower.");
             }
         }

        System.out.println("Attempts: " + attempts + ".");



    }
}
