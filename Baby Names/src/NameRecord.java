/*
 * NameRecord.java - CS 314 Assignment 3
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name: Erik Buls
 * Email address: esb2445@my.utexas.edu
 * UTEID: esb2445
 */

import java.util.ArrayList;

public class NameRecord implements Comparable<NameRecord> {

    //class variables
    private static final int decadeIncrement = 10;

    //instance variables
    private final String name;
    private final int baseDecade;
    private final ArrayList<Integer> rankings;
    private final int numOfDecades;

    /**
     * Construct a new NameRecord object based on data inputted.
     *
     * @param newName         stores the name of the new object
     * @param newRankings     stores the rankings of the new object
     * @param newBaseDecade   stores the baseDecade of the new object
     * @param newNumOfDecades stores the number of decades that the array should cover
     *
     */
    public NameRecord(String newName, ArrayList<Integer> newRankings,
                      int newBaseDecade, int newNumOfDecades) {

        name = newName;
        rankings = newRankings;
        baseDecade = newBaseDecade;
        numOfDecades = newNumOfDecades;
    }

    /**
     * Get the name.
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Get the base decade.
     *
     * @return baseDecade
     */
    public int getBaseDecade() {
        return baseDecade;
    }

    /**
     * Get the number of decades that has a ranking.
     *
     * @return numOfDecades
     */
    public int getNumOfDecades() {
        return numOfDecades;
    }

    /**
     * Get the ranking for the decade inputted
     * <p>
     * pre: decade must be between 0 (inclusive) and rankings.size() (exclusive)
     *
     * @param decade stores decade of rank to return
     * @return ranking for that decade
     */
    public int getRank(int decade) {
        if (decade < 0 || decade >= rankings.size()) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "getRank. Parameter must be greater than or equal to 0 and less than " +
                    rankings.size() + ". decade: " + decade);
        }

        return rankings.get(decade);
    }

    /**
     * Get the most popular decade
     *
     * @return most popular decade
     */
    public int mostPopularDecade() {
        int topYear = 0;
        for (int i = 0; i < rankings.size(); i++) {
            if ((rankings.get(i) != 0 && rankings.get(topYear) == 0) ||
                    rankings.get(i) <= rankings.get(topYear)) {
                topYear = i;
            }
        }

        return baseDecade + (decadeIncrement * topYear);
    }

    /**
     * Get the most popular decade
     *
     * @return number of decades ranked in top 1000
     */
    public int numOfRankedDecades() {
        int rankedDecades = 0;
        for (int rank : rankings) {
            if (rank != 0) {
                rankedDecades++;
            }
        }

        return rankedDecades;
    }

    /**
     * Sees if name is ranked for every decade
     *
     * @return if name is ranked for every decade
     */
    public boolean allRanked() {
        return numOfRankedDecades() == rankings.size();
    }

    /**
     * Sees if name is ranked in only one decade
     *
     * @return if name is ranked in only one decade
     */
    public boolean oneRanked() {
        return numOfRankedDecades() == 1;
    }

    /**
     * Sees if name is constantly improving in rank over the decades
     *
     * @return if the name is improving each decade
     */
    public boolean improving() {
        if (rankings.size() < 2) {
            return false;
        }

        int prevInt = rankings.get(0);

        for (int i = 1; i < rankings.size(); i++) {
            int currentInt = rankings.get(i);

            if (currentInt == 0) {
                return false;
            }

            if (prevInt == 0 || currentInt < prevInt) {
                prevInt = currentInt;
            } else {
                return false;
            }
        }

        return true;
    }

    /**
     * Sees if name is constantly declining in rank over the decades
     *
     * @return if the name is declining each decade
     */
    public boolean declining() {
        if (rankings.size() < 2) {
            return false;
        }

        int prevInt = rankings.get(0);

        for (int i = 1; i < rankings.size(); i++) {
            int currentInt = rankings.get(i);

            // If previous was 0, nothing can decline further
            if (prevInt == 0) {
                return false;
            }

            if (currentInt == 0 || currentInt > prevInt) {
                prevInt = currentInt;
            } else {
                return false;
            }
        }

        return true;
    }

    /**
     * Override toString.
     *
     * @return a String with all elements of this NameRecord. Each year and its ranking is on a
     * separate line.
     */
    public String toString() {
        StringBuilder sb = new StringBuilder(name + "\n");
        for (int i = 0; i < rankings.size(); i++) {
            int currentDecade = baseDecade + (decadeIncrement * i);
            sb.append(String.format("%d: %d\n", currentDecade, rankings.get(i)));
        }

        return sb.toString();
    }

    /**
     * Compares two NameRecord objects
     *
     * @param other the object to be compared.
     * @return String comparison of their names
     */
    public int compareTo(NameRecord other) {
        if (other == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "compareTo. Parameter must be not be null. " +
                    "other: null");
        }

        return name.compareTo(other.name);
    }
}
