package nnauta_week13;

/**
 * @Course: SDEV 250 ~ Java Programming I
 * @Author Name: Nate Nauta
 * @Assignment Name: Abstract Classes
 * @Date: Jul 29, 2025
 * @Description: Week 13 Assignment regarding abstract classes and contract
 * relationships
 */
//Imports
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

//Begin Class Nnauta_Week13
public class Nnauta_Week13 {

    //Begin Main Method
    public static void main(String[] args) {

        //Declarations and initializations
        char dwInput;

        Scanner sc = new Scanner(System.in); //initializing scanner
        Validator validator = new Validator(); //initializing input validation methods

        //initializing all of the arraylists
        List<Instrument> brassList = new ArrayList<>();
        List<Instrument> stringList = new ArrayList<>();
        List<Instrument> woodwindList = new ArrayList<>();
        List<Instrument> percussionList = new ArrayList<>();

        System.out.println("Welcome to the Week 13 Instrument Sorting Tool");

        //Core Logic
        do {
            System.out.println("""
                               
                        Please select from the following instrument families:
                        1. Brass
                        2. String
                        3. Woodwind
                        4. Percussion
                        5. Display all Instruments
                        6. Exit""");
            int userSelection = validator.getValidInt16("=>   ");

            if (userSelection == 6) {
                dwInput = 'n';
            } else {
                manager(sc, validator, userSelection,
                        brassList, stringList, woodwindList, percussionList);
                dwInput = validator.getValidYN("Enter more instruments? (y/n) =>   ");
            }

        } while (dwInput == 'y');

        System.out.print("Thanks for using this sorting tool.\n");
        sc.close();
    }
    //End Main Method 

    /**
     * Method manager - flow control, built to loop *** NOTE - I wanted to clean
     * up this method to not have cases 1-4 all use the same strand of logic,
     * but it was a lot to refactor just now. -NN
     *
     * @param sc - scanner object
     * @param validator - validation object
     * @param userSelection - gets user selection from main method to determine
     * function
     * @param brassList - object of brass instruments
     * @param stringList - object of strings instruments
     * @param woodwindList - object of woodwind instruments
     * @param percussionList - object of percussion instruments
     */
    public static void manager(Scanner sc, Validator validator, int userSelection,
            List<Instrument> brassList,
            List<Instrument> stringList,
            List<Instrument> woodwindList,
            List<Instrument> percussionList) {

        switch (userSelection) {
            case 1, 2, 3, 4 -> { //Brass

                buildList(validator, sc, userSelection,
                        brassList, stringList, woodwindList, percussionList);

                showLittleList(validator, sc, userSelection,
                        brassList, stringList, woodwindList, percussionList);
            }

            case 5 -> { //display all
                System.out.println("\nDisplaying All Logged Instruments");
                for (Instrument instrument : brassList) {
                    System.out.println("   " + instrument.getDisplayDescription());
                }
                for (Instrument instrument : stringList) {
                    System.out.println("   " + instrument.getDisplayDescription());
                }
                for (Instrument instrument : woodwindList) {
                    System.out.println("   " + instrument.getDisplayDescription());
                }
                for (Instrument instrument : percussionList) {
                    System.out.println("   " + instrument.getDisplayDescription());
                }
            }

            default -> {
                throw new IllegalStateException("Unexpected user selection: "
                        + userSelection);
            }
        }
    }

    /**
     * Method buildList - Takes user input on which list they want to interact
     * with and runs the method contextual to that selection
     *
     * @param validator
     * @param sc
     * @param userSelection
     * @param brassList
     * @param stringList
     * @param woodwindList
     * @param percussionList
     */
    public static void buildList(Validator validator, Scanner sc, int userSelection,
            List<Instrument> brassList,
            List<Instrument> stringList,
            List<Instrument> woodwindList,
            List<Instrument> percussionList) {

        List<Instrument> sessionList;
        String sessionFamily;

        switch (userSelection) {
            case 1 -> {
                sessionList = brassList;
                sessionFamily = "brass";
            }
            case 2 -> {
                sessionList = stringList;
                sessionFamily = "string";
            }
            case 3 -> {
                sessionList = woodwindList;
                sessionFamily = "woodwind";
            }
            case 4 -> {
                sessionList = percussionList;
                sessionFamily = "percussion";
            }
            default ->
                throw new IllegalStateException("Unexpected selection.");
        }

        System.out.println("How many " + sessionFamily + " instruments would you "
                + "like to enter?");
        int entries = validator.getValidInt("=>   ");
        for (int n = 0; n < entries; n++) {
            System.out.print("Enter instrument #" + (n + 1) + " =>   ");
            String instrumentName = sc.nextLine();

            switch (userSelection) {
                case 1 ->
                    sessionList.add(new FamBrass(instrumentName));
                case 2 ->
                    sessionList.add(new FamStrings(instrumentName));
                case 3 ->
                    sessionList.add(new FamWoodwind(instrumentName));
                case 4 ->
                    sessionList.add(new FamPercussion(instrumentName));
                default ->
                    throw new IllegalStateException("Unexpected selection.");
            }
        }
    }

    /**
     * Method showLittleList - displays the list of all objects in the list,
     * contextual to user selection.
     *
     * @param validator
     * @param sc
     * @param userSelection
     * @param brassList
     * @param stringList
     * @param woodwindList
     * @param percussionList
     */
    public static void showLittleList(Validator validator, Scanner sc, int userSelection,
            List<Instrument> brassList,
            List<Instrument> stringList,
            List<Instrument> woodwindList,
            List<Instrument> percussionList) {

        List sessionList = new ArrayList<>();

        switch (userSelection) {
            case 1 ->
                sessionList = brassList;
            case 2 ->
                sessionList = stringList;
            case 3 ->
                sessionList = woodwindList;
            case 4 ->
                sessionList = percussionList;
        }

        char displayEm = validator.getValidYN("Display instruments? "
                + "(y/n) =>   ");
        if (displayEm == 'y') {
            System.out.println("The " + " instruments in the list are:");
            for (Object instrumentName : sessionList) {
                System.out.println(instrumentName);
            }
        }
    }
} //End Class Nnauta_Week13
