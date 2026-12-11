package P10_LargestAndSmallest;
/*
Project description:
Write a program with a loop that lets the user enter a series of integers. The user should
enter −99 to signal the end of the series. After all the numbers have been entered, the pro-
gram should display the largest and smallest numbers entered.
*/

import java.util.Scanner;

public class P10_LargestAndSmallest
{
    public static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args)
    {
        while (true)
        {
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            while (true)
            {
                System.out.print("Enter an integer (or \"end\" to end): ");
                String response = scanner.nextLine();
                
                //Checks if the response was "end"
                if (response.equalsIgnoreCase("end")) { break; }
                
                try
                {
                    //Converts the response into an integer and compares it to the min and max
                    int num = Integer.parseInt(response);
                    
                    if (num > max) { max = num; }
                    if (num < min) { min = num; }
                }
                catch (NumberFormatException _)
                {
                    System.out.println("\nPlease enter a whole number");
                }
            }
            
            
            
            //Prints out the results
            System.out.println("\nMin value: "+ min);
            System.out.println("Max value: "+ max);
            
            
            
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
