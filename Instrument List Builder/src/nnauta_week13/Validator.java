package nnauta_week13;

/**
 * @Course: SDEV 250 ~ Java Programming I
 * @Author Name: Nate Nauta
 * @Assignment Name: Abstract Classes
 * @Date: Jul 29, 2025
 * @Subclass Validator Description: validation and error handling methods
 */
//Imports
import java.util.InputMismatchException;
import java.util.Scanner;

//Begin Subclass Validator
public class Validator {

    Scanner sc = new Scanner(System.in); //instantiate scanner

    /**
     * Method getValidInt - prompts user for int, rejects invalid inputs and
     * anything not bigger than 0.
     *
     * @param prompt
     * @return a valid integer supplied by user
     */
    public int getValidInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = sc.nextInt();
                sc.nextLine();

                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Input must be greater than zero.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer.");
                sc.nextLine();
            }
        }
    }

    /**
     * Method getValidInt16 - prompts user for int, rejects invalid inputs and
     * anything not in range 1-6
     *
     * @param prompt
     * @return a valid integer supplied by user between 1 and 6
     */
    public int getValidInt16(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = sc.nextInt();
                sc.nextLine();

                if (value <= 0 || value >= 6) {
                    System.out.println("Invalid input. Please enter a number "
                            + "between 1 and 6.");
                } else {
                    return value;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer.");
                sc.nextLine();
            }
        }
    }

    /**
     * Method getValidYN - makes sure a char entered in yes/no if statements is
     * valid
     *
     * @param prompt
     * @return a single char "y" or "n"
     */
    public char getValidYN(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            String trimmed = input.trim();

            if (trimmed.equalsIgnoreCase("y")) {
                return 'y';
            } else if (trimmed.equalsIgnoreCase("n")) {
                return 'n';
            } else {
                System.out.println("Invalid input. Please enter y or n.");
            }
        }
    }

} //End Subclass Validator
