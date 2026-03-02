import java.util.Random;
import java.util.Scanner;

public class GuessNumGame {

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int secretNumber = random.nextInt(10) + 1;
        int guessNum = 0;

        while (guessNum != secretNumber) {
            
        
        System.out.println("Enter a guessing number: ");

        guessNum = scanner.nextInt();
        
        if (guessNum == secretNumber) {
            System.out.println("guess is correct, congratulation");
        } else if (guessNum < secretNumber) {
            System.out.println("guess number is low!");
            // scanner.nextInt();
            

        } else if(guessNum > secretNumber) {
            System.out.println("guess number is too high!");
            // scanner.nextInt();
        }
    }
    scanner.close();
        
    }

}
