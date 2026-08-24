/*
 * NameSurfer.java - CS 314 Assignment 3
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name: Erik Buls
 * Email address: esb2445@my.utexas.edu
 * UTEID: esb2445
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class NameSurfer {

    // TODO: explain your novel menu option here

    /** I added the option to display all names that are palindromes,
     *  meaning that any name that is spelt the same backwards is shown
     *  EX: Ava
     *
     */

    // TODO: explain your interesting search / trend here

    /**
     * I decided to look at some names of popular movie character names
     * to see if there was a big increase in the use of the main character's
     * name after a popular movie was released. As shown by the trends below,
     * it can be confirmed that movies do tend to revitalize names.
     * <p>
     * Star Wars IV 1977:
     * Luke
     * 1900: 388
     * 1910: 441
     * 1920: 473
     * 1930: 573
     * 1940: 586
     * 1950: 585
     * 1960: 384
     * 1970: 228
     * 1980: 112
     * 1990: 94
     * 2000: 59
     * <p>
     * Avatar 2009:
     * Jake
     * 1900: 262
     * 1910: 312
     * 1920: 323
     * 1930: 479
     * 1940: 484
     * 1950: 630
     * 1960: 751
     * 1970: 453
     * 1980: 225
     * 1990: 117
     * 2000: 97
     * <p>
     * The Little Mermaid (1989):
     * Ariel
     * 1900: 0
     * 1910: 0
     * 1920: 0
     * 1930: 0
     * 1940: 0
     * 1950: 0
     * 1960: 741
     * 1970: 582
     * 1980: 388
     * 1990: 117
     * 2000: 186
     */

    // TODO: add test code for NameRecord class here
    public static void nameRecordTests() {
        //test 1, getName
        String name = "Tywin";
        ArrayList<Integer> rankings = new ArrayList<>(Arrays.asList(262, 312, 323, 479));
        int baseDecade = 1900;
        int numOfDecades = 4;
        NameRecord rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        String expectedName = "Tywin";
        String actualName = rawData1Record.getName();
        System.out.println("expected:\n" + expectedName);
        System.out.println("actual:\n" + actualName);
        if (expectedName.equals(actualName)) {
            System.out.println("Passed getName test 1.");
        } else {
            System.out.println("FAILED getName test 1.");
        }

        //test 2, getName
        name = "Tyrion";
        rankings = new ArrayList<>(Arrays.asList(2, 134, 222, 132));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedName = "Tyrion";
        actualName = rawData1Record.getName();
        System.out.println("expected:\n" + expectedName);
        System.out.println("actual:\n" + actualName);
        if (expectedName.equals(actualName)) {
            System.out.println("Passed getName test 2.");
        } else {
            System.out.println("FAILED getName test 2.");
        }

        //test 3, getBaseDecade
        name = "Jamie";
        rankings = new ArrayList<>(Arrays.asList(232, 134));
        numOfDecades = 2;
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        int expectedInt = 1900;
        int actualInt = rawData1Record.getBaseDecade();
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed getBaseDecade test 3.");
        } else {
            System.out.println("FAILED getBaseDecade test 3.");
        }

        //test 4, getBaseDecade
        name = "Jamie";
        rankings = new ArrayList<>(Arrays.asList(232, 134));
        baseDecade = 1950;
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedInt = 1950;
        actualInt = rawData1Record.getBaseDecade();
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed getBaseDecade test 4.");
        } else {
            System.out.println("FAILED getBaseDecade test 4.");
        }

        //test 5, getNumOfDecades
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(232, 134));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedInt = 2;
        actualInt = rawData1Record.getNumOfDecades();
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed getNumOfDecades test 5.");
        } else {
            System.out.println("FAILED getNumOfDecades test 5.");
        }

        //test 6, getNumOfDecades
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(262, 312, 323, 479));
        baseDecade = 1950;
        numOfDecades = 4;
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedInt = 4;
        actualInt = rawData1Record.getNumOfDecades();
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed getNumOfDecades test 6.");
        } else {
            System.out.println("FAILED getNumOfDecades test 6.");
        }

        //test 7, getRank
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(262, 312, 323, 479));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedInt = 323;
        actualInt = rawData1Record.getRank(2);
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed getRank test 7.");
        } else {
            System.out.println("FAILED getRank test 7.");
        }

        //test 8, getRank
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(262, 312, 323, 479, 892));
        baseDecade = 1900;
        numOfDecades = 5;
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedInt = 892;
        actualInt = rawData1Record.getRank(4);
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed getRank test 8.");
        } else {
            System.out.println("FAILED getRank test 8.");
        }

        //test 9, mostPopularDecade
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(262, 312, 323, 479, 892));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedInt = 1900;
        actualInt = rawData1Record.mostPopularDecade();
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed mostPopularDecade test 9.");
        } else {
            System.out.println("FAILED mostPopularDecade test 9.");
        }

        //test 10, mostPopularDecade
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(262, 312, 323, 479, 89, 67, 4, 1));
        numOfDecades = 8;
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedInt = 1970;
        actualInt = rawData1Record.mostPopularDecade();
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed mostPopularDecade test 10.");
        } else {
            System.out.println("FAILED mostPopularDecade test 10.");
        }

        //test 11, numOfRankedDecades
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedInt = 8;
        actualInt = rawData1Record.numOfRankedDecades();
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed numOfRankedDecades test 11.");
        } else {
            System.out.println("FAILED numOfRankedDecades test 11.");
        }

        //test 12, numOfRankedDecades
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(262, 1, 323, 479, 89, 0, 0, 0, 0, 0));
        numOfDecades = 10;
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedInt = 5;
        actualInt = rawData1Record.numOfRankedDecades();
        System.out.println("expected:\n" + expectedInt);
        System.out.println("actual:\n" + actualInt);
        if (expectedInt == actualInt) {
            System.out.println("Passed numOfRankedDecades test 12.");
        } else {
            System.out.println("FAILED numOfRankedDecades test 12.");
        }

        //test 13, allRanked
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(262, 1, 323, 479, 89, 132, 1, 1, 4, 0));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        boolean expectedBool = false;
        boolean actualBool = rawData1Record.allRanked();
        System.out.println("expected int:\n" + expectedBool);
        System.out.println("actual int:\n" + actualBool);
        if (expectedBool == actualBool) {
            System.out.println("Passed allRanked test 13.");
        } else {
            System.out.println("FAILED allRanked test 13.");
        }

        //test 14, allRanked
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(262, 1, 323, 479, 89, 132, 1, 1, 4, 56));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedBool = true;
        actualBool = rawData1Record.allRanked();
        System.out.println("expected:\n" + expectedBool);
        System.out.println("actual:\n" + actualBool);
        if (expectedBool == actualBool) {
            System.out.println("Passed allRanked test 14.");
        } else {
            System.out.println("FAILED allRanked test 14.");
        }

        //test 15, oneRanked
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0, 0));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedBool = false;
        actualBool = rawData1Record.oneRanked();
        System.out.println("expected:\n" + expectedBool);
        System.out.println("actual:\n" + actualBool);
        if (expectedBool == actualBool) {
            System.out.println("Passed oneRanked test 15.");
        } else {
            System.out.println("FAILED oneRanked test 15.");
        }

        //test 16, oneRanked
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(0, 0, 0, 0, 1, 0, 0, 0, 0, 0));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedBool = true;
        actualBool = rawData1Record.oneRanked();
        System.out.println("expected:\n" + expectedBool);
        System.out.println("actual:\n" + actualBool);
        if (expectedBool == actualBool) {
            System.out.println("Passed oneRanked test 16.");
        } else {
            System.out.println("FAILED oneRanked test 16.");
        }

        //test 17, improving
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(123, 456, 567, 678, 789, 567, 475, 965, 242, 342));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedBool = false;
        actualBool = rawData1Record.improving();
        System.out.println("expected:\n" + expectedBool);
        System.out.println("actual:\n" + actualBool);
        if (expectedBool == actualBool) {
            System.out.println("Passed improving test 17.");
        } else {
            System.out.println("FAILED improving test 17.");
        }

        //test 18, improving
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(0, 999, 888, 777, 666, 555, 444, 333, 222, 111));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedBool = true;
        actualBool = rawData1Record.improving();
        System.out.println("expected:\n" + expectedBool);
        System.out.println("actual:\n" + actualBool);
        if (expectedBool == actualBool) {
            System.out.println("Passed oneRanked test 18.");
        } else {
            System.out.println("FAILED oneRanked test 18.");
        }

        //test 19, declining
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedBool = false;
        actualBool = rawData1Record.declining();
        System.out.println("expected:\n" + expectedBool);
        System.out.println("actual:\n" + actualBool);
        if (expectedBool == actualBool) {
            System.out.println("Passed declining test 19.");
        } else {
            System.out.println("FAILED declining test 19.");
        }

        //test 20, declining
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(111, 222, 333, 444, 555, 666, 777, 888, 999, 0));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedBool = true;
        actualBool = rawData1Record.declining();
        System.out.println("expected:\n" + expectedBool);
        System.out.println("actual:\n" + actualBool);
        if (expectedBool == actualBool) {
            System.out.println("Passed declining test 20.");
        } else {
            System.out.println("FAILED declining test 20.");
        }

        //test 21, toString
        String expectedStr = "Cerci\n1900: 111\n1910: 222\n1920: 333\n1930: 444\n1940: " + "555\n1950: 666\n1960: 777\n1970: 888\n1980: 999\n1990: " + "0\n";
        String actualStr = rawData1Record.toString();

        System.out.println("expected:\n" + expectedStr);
        System.out.println("actual:\n" + actualStr);
        if (expectedStr.equals(actualStr)) {
            System.out.println("passed toString test 21.");
        } else {
            System.out.println("FAILED toString test 21.");
        }

        //test 22, toString
        name = "Cerci";
        rankings = new ArrayList<>(Arrays.asList(0, 0, 0));
        rawData1Record = new NameRecord(name, rankings, baseDecade, numOfDecades);

        expectedStr = "Cerci\n1900: 0\n1910: 0\n1920: 0\n";
        actualStr = rawData1Record.toString();

        System.out.println("expected:\n" + expectedStr);
        System.out.println("actual:\n" + actualStr);
        if (expectedStr.equals(actualStr)) {
            System.out.println("passed toString test 22.");
        } else {
            System.out.println("FAILED toString test 22.");
        }
    }

    // One of the basic data files given on the assignment.
    // Alter this to try different data files.
    private static final String NAME_FILE = "names.txt";

    // A few simple tests for the Names and NameRecord class.
    public static void simpleTest() {
        // raw data for Jake. Alter as necessary for your NameRecord
        String name = "Jake";
        ArrayList<Integer> rankings = new ArrayList<>(Arrays.asList(262, 312, 323, 479, 484, 630, 751, 453, 225, 117, 97));
        int baseDecade = 1900;
        int numOfDecades = 11;
        NameRecord jakeRecord = new NameRecord(name, rankings, baseDecade, numOfDecades);// complete with your constructor
        String expected = "Jake\n1900: 262\n1910: 312\n1920: 323\n1930: 479\n1940: " + "484\n1950: 630\n1960: 751\n1970: 453\n1980: 225\n1990: " + "117\n2000: 97\n";
        String actual = jakeRecord.toString();
        System.out.println("expected string:\n" + expected);
        System.out.println("actual string:\n" + actual);
        if (expected.equals(actual)) {
            System.out.println("passed Jake toString test.");
        } else {
            System.out.println("FAILED Jake toString test.");
        }

        // Some getName Tests
        Names names = new Names(getFileScannerForNames(NAME_FILE));
        String[] testNames = {"Isabelle", "isabelle", "sel", "X1178", "ZZ", "via", "kelly"};
        boolean[] expectNull = {false, false, true, true, true, true, false};
        for (int i = 0; i < testNames.length; i++) {
            performGetNameTest(names, testNames[i], expectNull[i]);
        }
    }

    // Checks if given name is present in Names.
    private static void performGetNameTest(Names names, String name, boolean expectNull) {

        System.out.println("Performing test for this name: " + name);
        if (expectNull) {
            System.out.println("Expected return value is null");
        } else {
            System.out.println("Expected return value is not null");
        }
        NameRecord result = names.getName(name);
        if ((expectNull && result == null) || (!expectNull && result != null)) {
            System.out.println("PASSED TEST.");
        } else {
            System.out.println("Failed test");
        }
    }

    // main method. Driver for the whole program
    public static void main(String[] args) {

        Scanner fileScanner = getFileScannerForNames(NAME_FILE);
        Names namesDatabase = new Names(fileScanner);
        fileScanner.close();
        runOptions(namesDatabase);
    }

    /* pre: namesDatabase != null
     * Ask user for options to perform on the given Names object.
     * Creates a Scanner connected to System.in.
     */
    private static void runOptions(Names namesDatabase) {
        Scanner keyboard = new Scanner(System.in);
        MenuChoices[] menuChoices = MenuChoices.values();
        MenuChoices menuChoice;
        do {
            showMenu();
            int userChoice = getChoice(keyboard) - 1;
            menuChoice = menuChoices[userChoice];
            if (menuChoice == MenuChoices.SEARCH) {
                search(namesDatabase, keyboard);
            } else if (menuChoice == MenuChoices.ONE_NAME) {
                oneName(namesDatabase, keyboard);
            } else if (menuChoice == MenuChoices.APPEAR_ONCE) {
                appearOnce(namesDatabase);
            } else if (menuChoice == MenuChoices.APPEAR_ALWAYS) {
                appearAlways(namesDatabase);
            } else if (menuChoice == MenuChoices.ALWAYS_MORE) {
                alwaysMore(namesDatabase);
            } else if (menuChoice == MenuChoices.ALWAYS_LESS) {
                alwaysLess(namesDatabase);
            } else if (menuChoice == MenuChoices.STUDENT_SEARCH) {
                isPalindrome(namesDatabase);
            }
        } while (menuChoice != MenuChoices.QUIT);
        keyboard.close();
    }

    /* Create a Scanner and return connected to a File with the given name.
     * pre: fileName != null
     * post: Return a Scanner connected to the file or null
     * if the File does not exist in the current directory.
     */
    private static Scanner getFileScannerForNames(String fileName) {
        Scanner sc = null;
        try {
            sc = new Scanner(new File(fileName));
        } catch (FileNotFoundException e) {
            System.out.println("\n***** ERROR IN READING FILE ***** ");
            System.out.println("Can't find this file " + fileName + " in the current directory.");
            System.out.println("Error: " + e);
            String currentDir = System.getProperty("user.dir");
            System.out.println("Be sure " + fileName + " is in this directory: ");
            System.out.println(currentDir);
            System.out.println("\nReturning null from method.");
            sc = null;
        }
        return sc;
    }

    /* Display the names that are spelled the same backwards
     * pre: n != null
     * post: print out names that are spelled the same backwards
     */
    private static void isPalindrome(Names namesDatabase) {
        if (namesDatabase == null) {
            throw new IllegalArgumentException("The parameter" + " namesDatabase cannot be null");
        }

        ArrayList<String> names = namesDatabase.getPalindromes();
        System.out.println(names.size() + " names are palindromes.");
        for (String name : names) {
            System.out.println(name);
        }
    }

    /* Display the names that have appeared in every decade.
     * pre: n != null
     * post: print out names that have appeared in ever decade
     */
    private static void appearAlways(Names namesDatabase) {
        if (namesDatabase == null) {
            throw new IllegalArgumentException("The parameter namesDatabase cannot be null");
        }

        ArrayList<String> names = namesDatabase.rankedEveryDecade();
        System.out.println(names.size() + " names appear in every decade. The names are: ");
        for (String name : names) {
            System.out.println(name);
        }
    }

    /* Display the names that have appeared in only one decade.
     * pre: n != null
     * post: print out names that have appeared in only one decade
     */
    private static void appearOnce(Names namesDatabase) {
        if (namesDatabase == null) {
            throw new IllegalArgumentException("The parameter" + " namesDatabase cannot be null");
        }

        ArrayList<String> names = namesDatabase.rankedOnlyOneDecade();
        System.out.println(names.size() + " names appear in exactly one decade. The names are: ");
        for (String name : names) {
            System.out.println(name);
        }
    }

    /* Display the names that have gotten more popular
     * in each successive decade.
     * pre: n != null
     * post: print out names that have gotten more popular in each decade
     */
    private static void alwaysMore(Names namesDatabase) {
        if (namesDatabase == null) {
            throw new IllegalArgumentException("The parameter" + " namesDatabase cannot be null");
        }

        ArrayList<String> names = namesDatabase.alwaysMorePopular();
        System.out.println(names.size() + " names are more popular in every decade.");
        for (String name : names) {
            System.out.println(name);
        }
    }

    /* Display the names that have gotten less popular
     * in each successive decade.
     * pre: n != null
     * post: print out names that have gotten less popular in each decade
     */
    private static void alwaysLess(Names namesDatabase) {
        if (namesDatabase == null) {
            throw new IllegalArgumentException("The parameter" + " namesDatabase cannot be null");
        }

        ArrayList<String> names = namesDatabase.alwaysLessPopular();
        System.out.println(names.size() + " names are less popular in every decade.");
        for (String name : names) {
            System.out.println(name);
        }
    }

    /* Display the data for one name or state that name has never been ranked.
     * pre: n != null, keyboard != null and is connected to System.in
     * post: print out the data for n or a message that n has never been in the
     * top 1000 for any decade
     */
    private static void oneName(Names namesDatabase, Scanner keyboard) {
        // Note, no way to check if keyboard actually connected to System.in
        // so we simply assume it is.
        if (namesDatabase == null || keyboard == null) {
            throw new IllegalArgumentException("The parameters cannot be null");
        }

        System.out.print("Enter a name: ");
        String name = keyboard.nextLine();
        NameRecord nameData = namesDatabase.getName(name);
        if (nameData == null) {
            System.out.println("\n" + name + " does not appear in any decade.");
        } else {
            System.out.println(nameData);
        }
    }

    /* Display all names that contain a substring from the user
     * and the decade they were most popular.
     * pre: n != null, keyboard != null and is connected to System.in
     * post: display the data for each name.
     */
    private static void search(Names namesDatabase, Scanner keyboard) {
        // Note, no way to check if keyboard actually connected to System.in
        // so we simply assume it is.
        if (namesDatabase == null || keyboard == null) {
            throw new IllegalArgumentException("The parameters cannot be null");
        }

        System.out.print("Enter a partial name: ");
        String name = keyboard.nextLine();
        ArrayList<NameRecord> matchedNames = namesDatabase.getMatches(name);
        System.out.println("\nThere are " + matchedNames.size() + " matches for " + name + ".");
        if (!matchedNames.isEmpty()) {
            System.out.println("\nThe matches with their highest ranking decade are:");
            for (NameRecord nameData : matchedNames) {
                System.out.println(nameData.getName() + " " + nameData.mostPopularDecade());
            }
        }

    }

    /* Get choice from the user keyboard != null and is connected to System.in
     * return an int that is >= MenuChoices.SEARCH.ordinal()
     *  and <= MenuChoices.QUIT.ordinal().
     */
    private static int getChoice(Scanner keyboard) {
        // Note, no way to check if keyboard actually connected to System.in
        // so we simply assume it is.
        if (keyboard == null) {
            throw new IllegalArgumentException("The parameter keyboard cannot be null");
        }
        int choice = getInt(keyboard, "Enter choice: ");
        keyboard.nextLine();
        // Add one due to zero based indexing of enums, but 1 based indexing of menu.
        final int MAX_CHOICE = MenuChoices.QUIT.ordinal() + 1;
        while (choice < 1 || choice > MAX_CHOICE) {
            System.out.println();
            System.out.println(choice + " is not a valid choice");
            choice = getInt(keyboard, "Enter choice: ");
            keyboard.nextLine();
        }
        return choice;
    }

    /* Ensure an int is entered from the keyboard.
     * pre: s != null and is connected to System.in
     * post: return the int typed in by the user.
     */
    private static int getInt(Scanner s, String prompt) {
        // Note, no way to check if keyboard actually connected to System.in
        // so we simply assume it is.
        if (s == null) {
            throw new IllegalArgumentException("The parameter s cannot be null");
        }
        System.out.print(prompt);
        while (!s.hasNextInt()) {
            s.next();
            System.out.println("That was not an int.");
            System.out.print(prompt);
        }
        return s.nextInt();
    }

    // Show the user the menu.
    private static void showMenu() {
        System.out.println();
        System.out.println("Options:");
        System.out.println("Enter 1 to search for names.");
        System.out.println("Enter 2 to display data for one name.");
        System.out.println("Enter 3 to display all names that appear in only " + "one decade.");
        System.out.println("Enter 4 to display all names that appear in all " + "decades.");
        System.out.println("Enter 5 to display all names that are more popular " + "in every decade.");
        System.out.println("Enter 6 to display all names that are less popular " + "in every decade.");
        System.out.println("Enter 7 to display all names that are palindromes.");
        System.out.println("Enter 8 to quit.");
        System.out.println();
    }

    /**
     * An enumerated type to hold the menu choices
     * for the NameSurfer program.
     */
    private static enum MenuChoices {
        SEARCH, ONE_NAME, APPEAR_ONCE, APPEAR_ALWAYS, ALWAYS_MORE, ALWAYS_LESS, STUDENT_SEARCH, QUIT;
    }
}