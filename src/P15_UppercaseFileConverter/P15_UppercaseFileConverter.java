package P15_UppercaseFileConverter;
/*
Project description:
Write a program that asks the user for the names of two files. The first file should be opened
for reading and the second file should be opened for writing. The program should read
the contents of the first file, change all characters to uppercase, and store the results in the
second file. The second file will be a copy of the first file, except that all the characters will
be uppercase. Use Notepad or another text editor to create a simple file that can be used
to test the program.
*/

import java.util.Scanner;
import java.io.*;

public class P15_UppercaseFileConverter
{
    public static Scanner scanner = new Scanner(System.in);
    
    //Asks for a file, then checks if it exists
    //Will only return existing files if shouldExist is true, and only non-existing files when false
    public static File askFile(String question, boolean shouldExist)
    {
        while (true)
        {
            System.out.print(question);
            File file = new File(scanner.nextLine());
            
            //Checks if the file exists and if that's the goal
            if (shouldExist) 
            {
                if (file.exists()) { return file; }
                System.out.println("\nFile not found, please try again");
            }
            else
            {
                if (!file.exists()) { return file; }
                System.out.println("\nFile already exists, please try again");
            }
        }
    }
    
    public static void main(String[] args)
    {
        while (true)
        {
            try
            {
                //Asks for the file names
                File inputFile = askFile("Enter the input file: ", true);
                File outputFile = askFile("Enter the output file: ", false);
                
                Scanner fileIn = new Scanner(inputFile);
                PrintWriter fileOut = new PrintWriter(outputFile);
                
                
                
                //Goes through each line, capitalizes, then writes to fileOut
                while (fileIn.hasNextLine())
                {
                    String line = fileIn.nextLine();
                    fileOut.println(line.toUpperCase());
                }
                
                fileIn.close();
                fileOut.close();
            }
            catch (IOException _)
            {
                System.out.println("\nSomething went wrong");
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
