/*
 * Name: Ch12 Exceptions Practice 
 * Purpose: Creates an array of 100 randomly chose integers then
 * prompts the user to enter the index of the array, then displays the corresponding element value. If the specified index is out of bounds, display the message "Out of Bounds".
 * Programmer: Sham Nemer
 * Date: 11 / 05 / 2025
 */

// Importing all classes needed for getting a random integer and user input 
import java.util.Random;
import java.util.Scanner;

// Implementing the main class
public class ch12Exceptions {
    // Implementing the main method
    public static void main(String[] args) {
        // Create an array of 100 random integers
        int[] numbers = new int[100];
        Random rand = new Random();
        for (int i = 0; i < numbers.length; i++) {
            // Ensuring the random integers are between 0 and 999
            numbers[i] = rand.nextInt(1000); 
        }

        // Prompting the user to enter the index of the array
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter an index (0-99): ");
        int index = scanner.nextInt();

        // Outputting the corresponding element value or "Out of Bounds" message
        try {
            System.out.println("The element at index " + index + " is: " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Out of Bounds");
        }
    }
}
