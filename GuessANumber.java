
import java.util.Random;
import java.util.Scanner;
public class guessANumber {
    private static Random randomNumber=new Random();
    private static int rRandomNumber =randomNumber.nextInt(100) + 1;
    private static int guess = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Guess a Number Game!");
        while(guess!= rRandomNumber) {
            System.out.println("Guess a number between 1 and 100:");
            guess = sc.nextInt();
            if(guess > rRandomNumber) {
                System.out.println("Too high! Try again.");
            } else if(guess < rRandomNumber) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Congratulations! You guessed the number " + rRandomNumber);
            }
        }
        sc.close();
    }
}