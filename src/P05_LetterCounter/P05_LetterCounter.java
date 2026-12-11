package P05_LetterCounter;
/*
Project description:
Write a program that asks the user to enter a string, and then asks the user to enter a character.
The program should count and display the number of times that the specified character appears in the string.
*/

import java.util.Scanner;

public class P05_LetterCounter
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        while (true)
        {
            //Asks for the string and char
            String str;
            while (true)
            {
                System.out.print("Enter any string: ");
                str = scanner.nextLine();
                if (str.length() > 0) { break; }
                System.out.println("\nPlease enter something");
            }
            
            char targetCh;
            while (true)
            {
                try
                {
                    System.out.print("Enter a character: ");
                    String targetStr = scanner.nextLine();
                    if (targetStr.length() == 1)
                    {
                        targetCh = targetStr.charAt(0);
                        break;
                    }
                    System.out.println("\nPlease enter just one character");
                }
                catch (java.lang.StringIndexOutOfBoundsException _)
                {
                    System.out.println("\nPlease enter something");
                }
            }
            
            
            
            //Counts the occurrences of ch in str
            int numFound = 0;
            for (char ch : str.toCharArray())
            {
                if (ch == targetCh) { numFound++; }
            }
            System.out.println("Number of occurrences found: "+ numFound);
            
            
            
            //Asks if the user would like to repeat the calculation
            while (true)
            {
                System.out.print("\nWould you like to run the calculation again? (y/n) ");
                String response = scanner.nextLine().toLowerCase();
                
                if (response.startsWith("y")) { break; }
                else if (response.startsWith("n")) { return; }
                System.out.println("Please enter either \"y\" (for yes) or \"n\" (for no)");
            }
        }
    }
    
}
