package P17_RandomNumberGuessingGame;
/*
Project description:
Write a program that generates a random number and asks the user to guess what the
number is. If the user’s guess is higher than the random number, the program should display
“Too high, try again.” If the user’s guess is lower than the random number, the program
should display “Too low, try again.” The program should use a loop that repeats until the
user correctly guesses the random number.
*/

import java.util.Scanner;

public class P17_RandomNumberGuessingGame
{
    public static Scanner scanner = new Scanner(System.in);
    
    //Repeatedly asks the given question until the user puts in a positive integer less than max
    public static int askPosInt(String question, int max)
    {
        while (true)
        {
            try
            {
                System.out.print(question);
                double num = scanner.nextDouble();
                scanner.nextLine();
                
                if (0 <= num && num <= max)
                {
                    if (num == (int)num) { return (int)num; }
                    System.out.println("\nPlease enter a whole number");
                }
                else
                {
                    System.out.println("\nPlease enter a number between 0 and "+max);
                }
            }
            catch (java.util.InputMismatchException _)
            {
                System.out.println("\nPlease enter a number");
                scanner.nextLine();
            }
        }
    }
    
    
    
    public static void main(String[] args)
    {
        while (true)
        {
            //Generates a random number from 1 to 100
            int answer = (int)(Math.random() * 100) + 1;
            
            //Allows the player to guess
            while (true)
            {
                int guess = askPosInt("Guess a number between 1 and 100 (or 0 to give up) ", 100);
                
                //If the player gave up
                if (guess == 0)
                {
                    System.out.println("\nThe answer was "+answer);
                    break;
                }
                
                
                //If the guess was correct
                if (guess == answer)
                {
                    System.out.println("\nCorrect!!!");
                    break;
                }
                
                //Gives the player feedback
                if (guess < answer) { System.out.println("\nToo low, try again"); }
                else { System.out.println("\nToo high, try again"); }
            }
            
            
            
            //Asks if the user would like to run it again
            while (true)
            {
                System.out.print("\nWould you like to run the program again? (y/n) ");
                String response = scanner.nextLine().toLowerCase();
                
                System.out.println();
                if (response.startsWith("y")) { break; }
                else if (response.startsWith("n")) { return; }
                System.out.println("Please enter either \"y\" (for yes) or \"n\" (for no)");
            }
        }
    }
    
}
