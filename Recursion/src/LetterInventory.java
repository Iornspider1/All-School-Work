/*
 * LetterInventory.java - CS 314 Assignment 7
 *
 * By signing my/our name(s) below, I/we affirm that this assignment is my/our
 * own work. I/we have neither given nor received unauthorized assistance on
 * this assignment.
 *
 * Name 1: Sneha Sri Prakash
 * Email address 1: ss235443@eid.utexas.edu
 * UTEID 1: ss235443
 *
 * Name 2: Erik Buls
 * Email address 2: esb2445@my.utexas.edu
 * UTEID 2: esb2445
 */


public class
LetterInventory {
    private final static int NUM_LETTERS = 26;
    private int[] occurrences = new int[NUM_LETTERS];
    private int numLetters = 0;
    private String phrase = "";


    public LetterInventory (String phrase){
        this.phrase = phrase.toLowerCase();
        phrase = this.phrase;
        for(int i = 0; i < phrase.length(); i++){
            char currChar = phrase.charAt(i);
            if('a' <= currChar && 'z' >= currChar){
                numLetters++;
                int index = currChar - 'a';
                occurrences[index]++;
            }
        }
    }


    public int get(char letter){
        letter = (letter + "").toLowerCase().charAt(0);
        return occurrences[letter - 'a'];
    }


    public int size(){
        return numLetters;
    }


    public boolean isEmpty(){
        return numLetters == 0;
    }


    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < occurrences.length; i++){
            int numDuplicates = occurrences[i];
            for(int j = 0; j < numDuplicates; j++){
                char charByIndex = (char)(i + 'a');
                sb.append(charByIndex);
            }
        }
        return sb.toString();
    }


    public LetterInventory add(LetterInventory other){
        return new LetterInventory(this.toString() + other.toString());
    }


    public LetterInventory subtract(LetterInventory other){
        LetterInventory result = new LetterInventory(this.toString());
        for(int i = 0; i < NUM_LETTERS; i++){
            result.occurrences[i] -= other.occurrences[i];
            result.numLetters -= other.occurrences[i];
            if(result.occurrences[i] < 0){
                return null;
            }
        }

        //phrase = result.toString();
        return result;
    }


    public boolean equals(Object other){
        if(!(other instanceof LetterInventory)){
            return false;
        }
        for(int i = 0; i < NUM_LETTERS; i++){
            if(this.occurrences[i] != ((LetterInventory) other).occurrences[i]){
                return false;
            }
        }
        return true;
    }
}
