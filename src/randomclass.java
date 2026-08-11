import java.util.Random;
import java.util.Scanner;
public class randomclass {
    static void main(String[] args) {
        Random r = new Random();
        Scanner s = new Scanner(System.in);
        int b = r.nextInt(1, 10);
        System.out.println("guess the number ");
        int guess = s.nextInt();
        int guesses = 0;

            if (b == guess) {
                System.out.println("you guessed it correct");
            } else if (b < guess) {
                System.out.println("the guess is high");
                guesses += 1;
            } else {
                System.out.println("the guess is low");
            }
        }
    }
