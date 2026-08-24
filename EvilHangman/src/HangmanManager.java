/*
 * HangmanManager.java - CS 314 Assignment 4
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name: Erik Buls
 * Email address: esb2445@my.utexas.edu
 * UTEID: esb2445
 *
 *  Citation: Sneha
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.TreeMap;

/**
 * Manages the details of EvilHangman. This class keeps track of the possible
 * words from a dictionary during rounds of hangman, based on guesses so far.
 */
public class HangmanManager {

    //Instance variables

    //Full dictionary of words
    private final Set<String> dictionary;
    //Number of wrong guesses left
    private int numGuess;
    //stores count for easy and medium difficulties
    private int diffCycleCount;
    //Difficulty selected
    private HangmanDifficulty diff;
    //Enable Debugging messages
    private boolean debugOn;
    //Active words from dictionary
    private ArrayList<String> currentWordList;
    //Current hangman pattern
    private String pattern;
    //Guesses made by player
    private ArrayList<Character> guesses;


    /**
     * Create a new HangmanManager from the provided set of words and phrases.
     * pre: words != null, words.size() > 0
     *
     * @param words   A set with the words for this instance of Hangman.
     * @param debugOn true if we should print out debugging to System.out.
     */
    public HangmanManager(Set<String> words, boolean debugOn) {
        this(words);
        this.debugOn = debugOn;
    }

    /**
     * Create a new HangmanManager from the provided set of words and phrases.
     * Debugging is off.
     * pre: words != null, words.size() > 0
     *
     * @param words A set with the words for this instance of Hangman.
     */
    public HangmanManager(Set<String> words) {
        dictionary = words;
        debugOn = false;
    }


    /**
     * Get the number of words in this HangmanManager of the given length.
     * pre: none
     *
     * @param length The given length to check.
     * @return the number of words in the original Dictionary with the given
     * length
     */
    public int numWords(int length) {
        int result = 0;
        for (String word : dictionary) {
            if (word.length() == length) {
                result++;
            }
        }
        return result;
    }


    /**
     * Get for a new round of Hangman. Think of a round as a complete game of
     * Hangman.
     *
     * @param wordLen    the length of the word to pick this time.
     *                   numWords(wordLen) > 0
     * @param numGuesses the number of wrong guesses before the player loses
     *                   the round. numGuesses >= 1
     * @param diff       The difficulty for this round.
     */
    public void prepForRound(int wordLen, int numGuesses, HangmanDifficulty diff) {
        this.numGuess = numGuesses;
        this.diff = diff;
        diffCycleCount = 1;
        currentWordList = new ArrayList<>();
        guesses = new ArrayList<>();
        StringBuilder createPattern = new StringBuilder();
        for (int i = 0; i < wordLen; i++) {
            createPattern.append("-");
        }
        pattern = createPattern.toString();

        //add all words that are the length of wordLen
        for (String word : dictionary) {
            if (word.length() == wordLen) {
                currentWordList.add(word);
            }
        }
    }


    /**
     * The number of words still possible (live) based on the guesses so far.
     * Guesses will eliminate possible words.
     *
     * @return the number of words that are still possibilities based on the
     * original dictionary and the guesses so far.
     */
    public int numWordsCurrent() {
        return currentWordList.size();
    }


    /**
     * Get the number of wrong guesses the user has left in this round (game)
     * of Hangman.
     *
     * @return the number of wrong guesses the user has left in this round
     * (game) of Hangman.
     */
    public int getGuessesLeft() {
        return numGuess;
    }


    /**
     * Return a String that contains the letters the user has guessed so far
     * during this round. The characters in the String are in alphabetical
     * order. The String is in the form [let1, let2, let3, ... letN].
     * For example: [a, c, e, s, t, z]
     *
     * @return a String that contains the letters the user has guessed so far
     * during this round.
     */
    public String getGuessesMade() {
        Collections.sort(guesses);
        return guesses.toString();
    }


    /**
     * Check the status of a character.
     *
     * @param guess The characater to check.
     * @return true if guess has been used or guessed this round of Hangman,
     * false otherwise.
     */
    public boolean alreadyGuessed(char guess) {
        return guesses.contains(guess);
    }


    /**
     * Get the current pattern. The pattern contains '-''s for unrevealed (or
     * guessed) characters and the actual character for "correctly guessed"
     * characters.
     *
     * @return the current pattern.
     */
    public String getPattern() {
        return pattern;
    }


    /**
     * Update the game status (pattern, wrong guesses, word list), based on
     * the given guess.
     * <p>
     * pre: char guess has not been guessed already. If it has, throw
     * an IllegalStateException.
     *
     * @param guess pre: !alreadyGuessed(ch), the current guessed character
     * @return return a tree map with the resulting patterns and the number of
     * words in each of the new patterns. The return value is for
     * testing and debugging purposes.
     */
    public TreeMap<String, Integer> makeGuess(char guess) {
        guess = Character.toLowerCase(guess);
        if (alreadyGuessed(guess)) {
            throw new IllegalStateException("Violation of precondition: " +
                    "makeGuess. The parameter may not be already guessed.");
        }

        guesses.add(guess);
        TreeMap<String, ArrayList<String>> possibleChoices = new TreeMap<>();

        //create all potential patterns and add all words that have the same
        //pattern to possibleChoices
        for (String word : currentWordList) {
            StringBuilder tempPattern = new StringBuilder(pattern);
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess) {
                    tempPattern.setCharAt(i, guess);
                }
            }

            String currentPattern = tempPattern.toString();
            populateChoices(possibleChoices, currentPattern, word);
        }

        TreeMap<String, Integer> choicesLengths = new TreeMap<>();
        for (String key : possibleChoices.keySet()) {
            choicesLengths.put(key, possibleChoices.get(key).size());
        }

        updateWordList(possibleChoices);
        debugMessage("DEBUGGING: New pattern is: " + pattern + ". New family has "
                + currentWordList.size() + " words.\n");
        return choicesLengths;
    }

    /**
     * Create all possible choices for the makeGuess method to use.
     *
     * @param possibleChoices stores TreeMap of all possible choices
     * @param key             stores the key currently being looked at
     * @param word            stores the word that will be added to the map
     */
    private void populateChoices(TreeMap<String, ArrayList<String>> possibleChoices,
                                 String key, String word) {
        if (!possibleChoices.containsKey(key)) {
            possibleChoices.put(key, new ArrayList<>());
        }
        possibleChoices.get(key).add(word);
    }

    /**
     * Update the current word list using difficulty selected by player.
     *
     * @param possibleChoices stores all possible combinations for new words to choose from.
     */
    private void updateWordList(TreeMap<String, ArrayList<String>> possibleChoices) {
        ArrayList<WordFamily> families = new ArrayList<>();
        for (String key : possibleChoices.keySet()) {
            families.add(new WordFamily(key, possibleChoices.get(key)));
        }

        //sort from hardest to easiest
        Collections.sort(families);
        int index = getFamilyIndex(families);
        diffCycleCount++;

        //get winning family
        WordFamily winningFamily = families.get(index);
        currentWordList = winningFamily.getWords();
        if (winningFamily.getPattern().equals(pattern)) {
            numGuess--;
        } else {
            pattern = winningFamily.getPattern();
        }
    }

    /**
     * Prints inputted debug message if debug is turned on.
     *
     * @param str stores the message to print to the console
     */
    private void debugMessage(String str) {
        if (debugOn) {
            System.out.println(str);
        }
    }

    /**
     * Gets the family index depending on the difficulty of the game.
     *
     * @param families stores the families of the possible choices
     * @return index based on difficulty
     */
    private int getFamilyIndex(ArrayList<WordFamily> families) {
        final int MEDIUM_DIFF_CYCLE = 4, MEDIUM_PATTERN_INDEX = 1,
                EASY_DIFF_CYCLE = 2, EASY_PATTERN_INDEX = 1;
        int index = 0;

        if (diff == HangmanDifficulty.HARD) {
            debugMessage("\nDEBUGGING: Picking hardest list.");
            return index;
        }

        int cycle;
        int patternIndex;

        if (diff == HangmanDifficulty.MEDIUM) {
            cycle = MEDIUM_DIFF_CYCLE;
            patternIndex = MEDIUM_PATTERN_INDEX;
        } else {
            cycle = EASY_DIFF_CYCLE;
            patternIndex = EASY_PATTERN_INDEX;
        }

        if (diffCycleCount % cycle == 0) {
            if (families.size() > patternIndex) {
                index = patternIndex;
                debugMessage("\nDEBUGGING: Difficulty second hardest pattern and list.\n");
            } else {
                debugMessage("\nDEBUGGING: Should pick second hardest pattern this turn," +
                        " but only one pattern available.");
                debugMessage("\nDEBUGGING: Picking hardest list.");
            }
        } else {
            debugMessage("\nDEBUGGING: Picking hardest list.");
        }
        return index;
    }

    /**
     * Return the secret word this HangmanManager finally ended up picking for
     * this round. If there are multiple possible words left one is selected
     * at random.
     * pre: numWordsCurrent() > 0
     *
     * @return return the secret word the manager picked.
     */
    public String getSecretWord() {
        int size = currentWordList.size();
        return currentWordList.get((int) (Math.random() * size));
    }

    /**
     * Returns the number of correct letters in a pattern
     *
     * @param pattern stores the key being analyzed
     * @return number of characters that aren't '-'
     */
    private int countCorrectLetters(String pattern) {
        int result = 0;
        for (int i = 0; i < pattern.length(); i++) {
            if (pattern.charAt(i) != '-') {
                result++;
            }
        }
        return result;
    }

    /**
     * Manages the possible choices of HangmanManager. This class keeps track of the possible
     * keys during rounds of hangman.
     */
    private class WordFamily implements Comparable<WordFamily> {

        //Instance variables

        //Key pertaining to the possible choice
        private String pattern;
        //Value pertaining to the possible choice
        private ArrayList<String> words;

        /**
         * Create a new WordFamily from the provided pattern and wordList
         *
         * @param pattern stores the key for the WordFamily class
         * @param words   stores the list of words for the WordFamily class
         */
        public WordFamily(String pattern, ArrayList<String> words) {
            this.pattern = pattern;
            this.words = words;
        }

        /**
         * Get the current pattern. The pattern contains '-''s for unrevealed (or
         * guessed) characters and the actual character for "correctly guessed"
         * characters.
         *
         * @return the current pattern.
         */
        public String getPattern() {
            return pattern;
        }

        /**
         * Returns the list of words for the WordFamily class
         *
         * @return list of words
         */
        public ArrayList<String> getWords() {
            return words;
        }

        /**
         * Returns the number of words for the WordFamily class
         *
         * @return size of words list
         */
        public int size() {
            return words.size();
        }

        /**
         * Compares this WordFamily to other WordFamily to check compare
         * Difficulty between them.
         *
         * @param other the object to be compared.
         * @return the relative difficulties between the compared objects
         */
        public int compareTo(WordFamily other) {
            //Larger family size comes first
            if (this.size() != other.size()) {
                return other.size() - this.size();
            }

            //Least letters correct comes first
            int letters = countCorrectLetters(this.pattern);
            int otherLetters = countCorrectLetters(other.pattern);

            if (letters != otherLetters) {
                return letters - otherLetters;
            }

            //Smallest ASCII value comes first
            return this.pattern.compareTo(other.pattern);
        }
    }
}