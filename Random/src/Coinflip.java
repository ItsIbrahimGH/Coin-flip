import java.util.Random;
import java.util.Scanner;

public class Coinflip {
    public static void main(String[] args) {
        System.out.println("guess a number");
        int i = new Scanner(System.in).nextInt();
        System.out.println("your guess was " + i);
        int answer = new Random().nextInt(2);
        if (i == answer) {
            System.out.println("You won");
        }
        String namedAnswer = "heads";
        if (answer == 1) {
            namedAnswer = "tails";
        }
        System.out.println("Correct answer is " + namedAnswer);
    }
}
