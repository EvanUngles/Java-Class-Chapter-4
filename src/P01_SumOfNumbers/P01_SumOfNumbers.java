package P01_SumOfNumbers;
/*
Project description:
Write a program that asks the user for a positive nonzero integer value. The program should
use a loop to get the sum of all the integers from 1 up to the number entered. For example,
if the user enters 50, the loop will find the sum of 1, 2, 3, 4, . . . 50.
*/

import java.util.Scanner;

public class P01_SumOfNumbers
{
    public static Scanner scanner = new Scanner(System.in);
    
    //Repeatedly asks the given question until the user puts in a positive integer
    public static int askPosInt(String question)
    {
        while (true)
        {
            try
            {
                System.out.print(question);
                double num = scanner.nextDouble();
                scanner.nextLine();
                
                if (num > 0)
                {
                    if (num == (int)num) { return (int)num; }
                    System.out.println("\nPlease enter a whole number");
                }
                else
                {
                    System.out.println("\nPlease enter a positive number");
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
            //Asks for the number
            int num = askPosInt("Enter a positive integer: ");

            //Finds the total of all numbers <= num
            int total = 0;
            for (int i = 1; i <= num; i++)
            {
                total += i;
            }

            System.out.println("The total of 1 through "+num+" is "+total);
            
            
            
            //Asks if the user would like to run it again
            while (true)
            {
                System.out.print("\nWould you like to run the program again? (y/n) ");
                String response = scanner.nextLine().toLowerCase();
                
                if (response.startsWith("y")) { break; }
                else if (response.startsWith("n")) { return; }
                System.out.println("Please enter either \"y\" (for yes) or \"n\" (for no)");
            }
        }
    }
}
