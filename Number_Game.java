 import java.util.Scanner;

class Range {
    public int generate(int max, int min) {
        return (int) (Math.random() * (max - min + 1) + min);
    }
}

public class Number_Game {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        Range r = new Range();

        while (true) {

            System.out.print("Enter the minimum number: ");
            int min = s.nextInt();

            System.out.print("Enter the maximum number: ");
            int max = s.nextInt();

            int pc = r.generate(max, min); // computer generated number
            int TA = 0;                    // total attempts
            int maxAttempts = 5;           // maximum allowed attempts

            System.out.println("\nGuess the number between " + min + " and " + max);

            while (TA < maxAttempts) {
                System.out.print("Enter your guess: ");  
                int g = s.nextInt();
                TA++;

                if (g > pc) {
                    System.out.println("too high");
                } 
                else if (g < pc) {
                    System.out.println("too low");
                } 
                else {
                    System.out.println("Correct Guess!");
                    System.out.println("Total attempts: " + TA);
                    break;
                }

                System.out.println("Attempts left: " + (maxAttempts - TA));
            }

            if (TA == maxAttempts) {
                System.out.println("\n Game Over!");
                System.out.println("The correct number was: " + pc);
            }

            System.out.print("\nDo you want to play again? (y/n): ");
            String ch = s.next();

            if (!ch.equalsIgnoreCase("y")) {
                System.out.println("Thanks for playing");
                break;
            }
        }

        s.close();
    }
}
