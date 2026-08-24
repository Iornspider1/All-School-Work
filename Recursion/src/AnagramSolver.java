/*
 * AnagramSolver.java - CS 314 Assignment 7
 *
 * By signing my/our name(s) below, I/we affirm that this assignment is my/our
 * own work. I/we have neither given nor received unauthorized assistance on
 * this assignment.
 *
 * Name 1:
 * Email address 1:
 * UTEID 1:
 *
 * Name 2:
 * Email address 2:
 * UTEID 2:
 */

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Comparator;
import java.util.ArrayList;

public class AnagramSolver{

    private Map<String, LetterInventory> dictionary; // maybe unneeded
    private Map<String, LetterInventory> eligible;
    private String[] keys;
    private LetterInventory[] values;
    private LetterInventory originalInv;
    private List<List<String>> possibleAnagrams;
    public static int callsCount;

    /*
     * pre: list != null
     *
     * @param list Contains the words to form anagrams from.
     */
    public AnagramSolver(Set<String> dictionary) {
        // TODO: add your code here
        this.dictionary = new TreeMap<>();
        for(String phrase : dictionary){
            LetterInventory phraseInv = new LetterInventory(phrase);
            this.dictionary.put(phrase, phraseInv);
        }
    }



    /*
     * Return a list of anagrams that can be formed from s with no more than
     * maxWords, unless maxWords is 0 in which case there is no limit on the
     * number of words in the anagram.
     * pre: maxWords >= 0, s != null, s contains at least one English letter.
     */
    public List<List<String>> getAnagrams(String s, int maxWords) {
        callsCount = 0;
        originalInv = new LetterInventory(s);
        eligible = new TreeMap<>();
        possibleAnagrams = new ArrayList<>();
        preprocess(s, maxWords);
        System.out.println(eligible.toString());
        if(!eligible.isEmpty()) {
            if (maxWords == 0) {
                getAnagramsRecurse(originalInv, s.length(), 0, new ArrayList<>());
            } else {
                getAnagramsRecurse(originalInv, maxWords, 0, new ArrayList<>());
            }
            Comparator<? super List<String>> AnagramComparator = new AnagramComparator();
            possibleAnagrams.sort(AnagramComparator);
        }
        //Pre-process
        //recursive
        //sort
        //return

        return possibleAnagrams;
    }


    private void preprocess(String s, int maxWords){
        for(String phrase : dictionary.keySet()){
            LetterInventory currentInv = dictionary.get(phrase);
            if(originalInv.subtract(currentInv) != null){
                if(maxWords == 1){
                    if(s.length() == phrase.length()){
                        eligible.put(phrase, currentInv);
                    }
                } else {
                    eligible.put(phrase, currentInv);
                }
            }
        }
        this.keys = eligible.keySet().toArray(new String[0]);
        this.values = eligible.values().toArray(new LetterInventory[0]);
    }


    private void getAnagramsRecurse(LetterInventory lettersLeft, int maxWords, int currentIndex, List<String> currentAnagrams){
        callsCount++;
        if(lettersLeft.isEmpty()){
            if(!possibleAnagrams.contains(currentAnagrams)){
                List<String> anagramsToAdd = new ArrayList<>(currentAnagrams);
                possibleAnagrams.add(anagramsToAdd);
            }
        } else if(currentAnagrams.size() < maxWords){
            for(int i = currentIndex; i < keys.length; i++){
                LetterInventory currentDictionary = values[i];
                if(lettersLeft.subtract(currentDictionary) != null){
                    currentAnagrams.add(keys[i]);
                    LetterInventory tempLettersLeft = lettersLeft.subtract(currentDictionary);
                    getAnagramsRecurse(tempLettersLeft, maxWords, i, currentAnagrams);
                    currentAnagrams.remove(keys[i]);
                }
            }
        }
    }


    private static class AnagramComparator implements Comparator<List<String>> {
        public int compare(List<String> a1, List<String> a2) {
            // code for compare
            if(a1.size() == a2.size()){
                for(int i = 0; i < a1.size(); i++){
                    if(!a1.get(i).equals(a2.get(i))){
                        return a1.get(i).compareTo(a2.get(i));
                    }
                }
            } else {
                return a1.size() - a2.size();
            }
            return 0;
        }
    }



}