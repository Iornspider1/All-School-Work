/*
 * Names.java - CS 314 Assignment 3
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name: Erik Buls
 * Email address: esb2445@my.utexas.edu
 * UTEID: esb2445
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 * A collection of NameRecords.
 * Stores NameRecord objects and provides methods to select NameRecords based
 * on various criteria.
 */
public class Names {
    //instance variables
    private final ArrayList<NameRecord> names = new ArrayList<>();

    /**
     * Construct a new Names object based on the data source the Scanner sc is
     * connected to. Assume the first two lines in the data source are the base
     * year and number of decades to use. Any lines without the correct number
     * of decades are discarded and are not part of the resulting Names object.
     * Any names with ranks of all 0 are discarded and not part of the
     * resulting Names object.
     *
     * @param sc Is connected to a data file with baby names
     *           and positioned at the start of the data source.
     */
    public Names(Scanner sc) {
        int baseDecade = Integer.parseInt(sc.nextLine());
        int numOfDecades = Integer.parseInt(sc.nextLine());
        while (sc.hasNextLine()) {
            ArrayList<Integer> rankings = new ArrayList<>();
            int unrankedCount = 0;
            int rankCounter = 0;
            Scanner scLine = new Scanner(sc.nextLine());
            String name = scLine.next();
            while (scLine.hasNextInt()) {
                int rank = scLine.nextInt();
                rankings.add(rank);
                if (rank == 0) {
                    unrankedCount++;
                }
                rankCounter++;
            }

            //if name is never ranked or not enough ranks, don't add
            if (unrankedCount < numOfDecades && rankCounter == numOfDecades) {
                names.add(new NameRecord(name, rankings, baseDecade, numOfDecades));
            }
            scLine.close();
        }
        sc.close();
        Collections.sort(names);
    }

    /**
     * Returns an ArrayList of NameRecord objects that contain a given
     * substring, ignoring case.  The names must be in sorted order based on
     * the names of the NameRecords.
     *
     * @param partialName != null, partialName.length() > 0
     * @return an ArrayList of NameRecords whose names contains partialName. If
     * there are no NameRecords that meet this criteria, returns an empty list.
     */
    public ArrayList<NameRecord> getMatches(String partialName) {
        ArrayList<NameRecord> matches = new ArrayList<>();
        for (NameRecord nameRecord : names) {
            if (nameRecord.getName().toLowerCase().contains(partialName.toLowerCase())) {
                matches.add(nameRecord);
            }
        }

        return matches;
    }

    /**
     * Returns an ArrayList of Strings of names that have been ranked in the
     * top 1000 or better for every decade. The Strings  must be in sorted
     * order based on the name of the NameRecords.
     *
     * @return A list of the names that have been ranked in the top 1000 or
     * better in every decade. The list is in sorted ascending order. If there
     * are no NameRecords that meet this criteria, returns an empty list.
     */
    public ArrayList<String> rankedEveryDecade() {
        ArrayList<String> matchNames = new ArrayList<>();
        for (NameRecord nameRecord : names) {
            if (nameRecord.allRanked()) {
                matchNames.add(nameRecord.getName());
            }
        }

        return matchNames;
    }

    /**
     * Returns an ArrayList of Strings of names that have been ranked in the
     * top 1000 or better in exactly one decade. The Strings must be in sorted
     * order based on the name of the NameRecords.
     *
     * @return A list of the names that have been ranked in the top 1000 or
     * better in exactly one decade. The list is in sorted ascending order. If
     * there are no NameRecords that meet this criteria, returns an empty list.
     */
    public ArrayList<String> rankedOnlyOneDecade() {
        ArrayList<String> matchNames = new ArrayList<>();
        for (NameRecord nameRecord : names) {
            if (nameRecord.oneRanked()) {
                matchNames.add(nameRecord.getName());
            }
        }

        return matchNames;
    }

    /**
     * Returns an ArrayList of Strings of names that have been getting more
     * popular every decade. The Strings must be in sorted order based on the
     * name of the NameRecords.
     *
     * @return A list of the names that have been getting more popular in every
     * decade. The list is in sorted ascending order. If there are no
     * NameRecords that meet this criteria, returns an empty list.
     */
    public ArrayList<String> alwaysMorePopular() {
        ArrayList<String> matchNames = new ArrayList<>();
        for (NameRecord nameRecord : names) {
            if (nameRecord.improving()) {
                matchNames.add(nameRecord.getName());
            }
        }

        return matchNames;
    }

    /**
     * Returns an ArrayList of Strings of names that have been getting less
     * popular every decade. The Strings  must be in sorted order based on the
     * name of the NameRecords.
     *
     * @return A list of the names that have been getting less popular in every
     * decade. The list is in sorted ascending order. If there are no
     * NameRecords that meet this criteria, returns an empty list.
     */
    public ArrayList<String> alwaysLessPopular() {
        ArrayList<String> matchNames = new ArrayList<>();
        for (NameRecord nameRecord : names) {
            if (nameRecord.declining()) {
                matchNames.add(nameRecord.getName());
            }
        }

        return matchNames;
    }

    public ArrayList<String> getPalindromes() {
        ArrayList<String> matchNames = new ArrayList<>();
        for (NameRecord nameRecord : names) {
            String name = nameRecord.getName();
            if (checkForPalindrome(name)) {
                matchNames.add(name);
            }
        }

        return matchNames;
    }

    public boolean checkForPalindrome(String name) {
        name = name.toLowerCase();
        for (int i = 0; i < name.length() / 2; i++) {
            if (name.charAt(i) != name.charAt(name.length() - 1 - i)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Return the NameRecord in this Names object that matches the given String
     * ignoring case.
     * <p>
     * pre: name != null
     *
     * @param name The name to search for.
     * @return The name record with the given name or null if no NameRecord in
     * this Names object contains the given name.
     */
    public NameRecord getName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("The parameter name cannot be null");
        }

        for (NameRecord nameRecord : names) {
            if (nameRecord.getName().equalsIgnoreCase(name)) {
                return nameRecord;
            }
        }

        return null;
    }
}