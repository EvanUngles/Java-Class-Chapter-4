package P22_SlotMachineSimulation;
/*
Project description:
A slot machine is a gambling device that the user inserts money into and then pulls a lever
(or presses a button). The slot machine then displays a set of random images. If two or more
of the images match, the user wins an amount of money that the slot machine dispenses
back to the user.
Create a program that simulates a slot machine. When the program runs, it should do
the following:
    • Ask the user to enter the amount of money he or she wants to enter into the slot machine.
    • Instead of displaying images, the program will randomly select a word from the following list:
        Cherries, Oranges, Plums, Bells, Melons, Bars
      To select a word, the program can generate a random number in the range of 0
      through 5. If the number is 0, the selected word is Cherries; if the number is 1, the
      selected word is Oranges; and so forth. The program should randomly select a word
      from this list three times and display all three of the words.
    • If none of the randomly selected words match, the program will inform the user that
      he or she has won $0. If two of the words match, the program will inform the user
      that he or she has won two times the amount entered. If three of the words match, the
      program will inform the user that he or she has won three times the amount entered.
    • The program will ask whether the user wants to play again. If so, these steps are
      repeated. If not, the program displays the total amount of money entered into the slot
      machine and the total amount won.
*/

import java.util.Scanner;
import java.math.BigDecimal;

public class P22_SlotMachineSimulation
{
    public static Scanner scanner = new Scanner(System.in);
    public static final String[] SYMBOLS = {"Cherry", "Orange", "Plum", "Bell", "Melon", "Bar"};
    
    //Repeatedly asks the given question until the user puts in a positive number less than max
    public static BigDecimal askMoney(String question, BigDecimal max)
    {
        while (true)
        {
            try
            {
                System.out.print(question);
                BigDecimal num = scanner.nextBigDecimal();
                scanner.nextLine();
                
                //Returns num if num is between 0 and max
                if (num.compareTo(BigDecimal.ZERO) > 0 && num.compareTo(max) <= 0)
                {
                    //Checks if there's less than 2 digits after the decimal place
                    if (num.scale() <= 2) { return num; }
                    System.out.println("\nNumber cannot have more than 2 digits after the decimal place");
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
    
    
    
    //Rolls the slot machine
    public static int rollSlots()
    {
        //Randomly selects the symbols
        int idx1 = (int)(SYMBOLS.length * Math.random());
        int idx2 = (int)(SYMBOLS.length * Math.random());
        int idx3 = (int)(SYMBOLS.length * Math.random());
        
        //Prints out the symbols
        System.out.println("Symbols: "+SYMBOLS[idx1]+", "+SYMBOLS[idx2]+", and "+SYMBOLS[idx3]);
        
        //Compares the symbols to find the number of matches
        int numMatches = 0;
        if (idx1 == idx2)      { numMatches++; }
        else if (idx2 == idx3) { numMatches++; }
        if (idx1 == idx3)      { numMatches++; }
        return numMatches;
    }
    
    
    
    public static void main(String[] args)
    {
        //The amount of money the user has left
        BigDecimal funds = new BigDecimal("100.00");
        
        while (true)
        {
            //Asks how much the user would like to bet
            BigDecimal bet = askMoney("Enter your bet: $", funds);
            funds = funds.subtract(bet);
            
            //Rolls the slot machine
            int numMatches = rollSlots();
            
            //Adds the winnings to the funds
            if (numMatches == 1)
            {
                BigDecimal amountWon = bet.multiply(new BigDecimal("2"));
                funds = funds.add(amountWon);
                System.out.println("2X WIN (+$"+amountWon+")");
            }
            else if (numMatches == 2)
            {
                BigDecimal amountWon = bet.multiply(new BigDecimal("3"));
                funds = funds.add(amountWon);
                System.out.println("3X WIN (+$"+amountWon+")");
            }
            
            //Prints out the current funds
            System.out.println("Current balance: " + funds);
            
            
            
            //Checks if the user can play again
            if (funds.compareTo(BigDecimal.ZERO) <= 0)
            {
                System.out.println("Better luck next time!");
                return;
            }
            
            //Asks if the user would like to play it again
            while (true)
            {
                System.out.print("\nWould you like to play again? (y/n) ");
                String response = scanner.nextLine().toLowerCase();
                
                System.out.println();
                if (response.startsWith("y")) { break; }
                else if (response.startsWith("n"))
                {
                    System.out.println("Thanks for playing!");
                    return;
                }
                System.out.println("Please enter either \"y\" (for yes) or \"n\" (for no)");
            }
        }
    }
}
