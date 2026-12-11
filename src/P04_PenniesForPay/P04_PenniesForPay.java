package P04_PenniesForPay;
/*
Project description:
Write a program that calculates the amount a person would earn over a period of time if his
or her salary is one penny the first day, two pennies the second day, and continues to double
each day. The program should display a table showing the salary for each day, and then
show the total pay at the end of the period. The output should be displayed in a dollar
amount, not the number of pennies.
Input Validation: Do not accept a number less than 1 for the number of days worked.
*/

import java.util.Scanner;

public class P04_PenniesForPay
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
            //Asks for the number of days
            int numDays = askPosInt("Enter the number of days: ");
            
            
            
            //Prints out the table and keeps a running total
            System.out.println("Day\t|  Salary\n-----------------");
            
            double currentSalary = 0.01;
            double totalEarned = 0.0;
            for (int day = 1; day <= numDays; day++)
            {
                System.out.printf(day+"\t|  $%,.2f\n", currentSalary);
                
                totalEarned += currentSalary;
                currentSalary *= 2;
            }
            
            //Prints out the final results
            System.out.printf("\nTotal earned: $%,.2f\n", totalEarned);
            
            
            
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
