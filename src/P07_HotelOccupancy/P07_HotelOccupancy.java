package P07_HotelOccupancy;
/*
Project description:
A hotel’s occupancy rate is calculated as follows:
    Occupancy rate = Number of rooms occupied / Total number of rooms
Write a program that calculates the occupancy rate for each floor of a hotel. The program
should start by asking for the number of floors in the hotel. A loop should then iterate once
for each floor. During each iteration, the loop should ask the user for the number of rooms
on the floor and the number of them that are occupied. After all the iterations, the program
should display the number of rooms the hotel has, the number of them that are occupied,
the number that are vacant, and the occupancy rate for the hotel.
Input Validation: Do not accept a value less than 1 for the number of floors. Do not accept
a number less than 10 for the number of rooms on a floor.
*/

import java.util.Scanner;

public class P07_HotelOccupancy
{
    public static Scanner scanner = new Scanner(System.in);
    
    //Repeatedly asks the given question until the user puts in a positive integer
    public static int askInt(String question, int min, int max)
    {
        while (true)
        {
            try
            {
                System.out.print(question);
                double num = scanner.nextDouble();
                scanner.nextLine();
                
                if (min <= num && num <= max)
                {
                    if (num == (int)num) { return (int)num; }
                    System.out.println("\nPlease enter a whole number");
                }
                else
                {
                    System.out.println("\nPlease enter a number between "+min+" and "+max);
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
            //Asks for the number of floors
            int numFloors = askInt("Enter the number of floors: ", 1, 99);
            System.out.println();

            //Iterates through each floor
            int totalRooms = 0;
            int totalOccupied = 0;
            for (int floor = 1; floor <= numFloors; floor++)
            {
                int numRooms = askInt("Total rooms on floor #"+floor+": ", 10, 999);
                int occupied = askInt("Occupied rooms on floor #"+floor+": ", 0, numRooms);

                totalRooms += numRooms;
                totalOccupied += occupied;
            }



            //Prints out the overall results
            System.out.println("\nTotal number of rooms: "+ totalRooms);
            System.out.println("Number of occupied rooms: "+ totalOccupied);
            System.out.println("Number of vacant rooms: "+ (totalRooms - totalOccupied));
            System.out.printf("Occupancy rate: %.3f\n", ((double)totalOccupied / totalRooms));
            
            
            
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
