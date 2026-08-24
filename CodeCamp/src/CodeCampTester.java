/*
 * CodeCampTester.java - CS314 Assignment 1
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 *  Name: Erik Buls
 *  Email address: esb2445@my.utexas.edu
 *  UTEID:esb2445
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/*
 * TODO: write results of shared birthdays experiments in this comment.
 *
 *  Q1. 47
 *
 *  Q2. 45
 *
 *  Q3. 50
 *
 *  Q4.
 *
    | Num people | Num of experiments with at least one shared pair | Percentage |
    ------------------------------------------------------------------------------
    |          2 |                                              132 |       0.00 |
    |          3 |                                              424 |       0.01 |
    |          4 |                                              818 |       0.02 |
    |          5 |                                             1405 |       0.03 |
    |          6 |                                             2008 |       0.04 |
    |          7 |                                             2797 |       0.06 |
    |          8 |                                             3796 |       0.08 |
    |          9 |                                             4762 |       0.10 |
    |         10 |                                             5777 |       0.12 |
    |         11 |                                             6998 |       0.14 |
    |         12 |                                             8306 |       0.17 |
    |         13 |                                             9634 |       0.19 |
    |         14 |                                            11145 |       0.22 |
    |         15 |                                            12639 |       0.25 |
    |         16 |                                            14229 |       0.28 |
    |         17 |                                            15822 |       0.32 |
    |         18 |                                            17294 |       0.35 |
    |         19 |                                            18939 |       0.38 |
    |         20 |                                            20600 |       0.41 |
    |         21 |                                            22158 |       0.44 |
    |         22 |                                            23799 |       0.48 |
    |         23 |                                            25440 |       0.51 |
    |         24 |                                            26937 |       0.54 |
    |         25 |                                            28511 |       0.57 |
    |         26 |                                            30049 |       0.60 |
    |         27 |                                            31228 |       0.62 |
    |         28 |                                            32731 |       0.65 |
    |         29 |                                            34010 |       0.68 |
    |         30 |                                            35295 |       0.71 |
    |         31 |                                            36589 |       0.73 |
    |         32 |                                            37584 |       0.75 |
    |         33 |                                            38712 |       0.77 |
    |         34 |                                            39838 |       0.80 |
    |         35 |                                            40764 |       0.82 |
    |         36 |                                            41604 |       0.83 |
    |         37 |                                            42425 |       0.85 |
    |         38 |                                            43320 |       0.87 |
    |         39 |                                            43931 |       0.88 |
    |         40 |                                            44586 |       0.89 |
    |         41 |                                            45092 |       0.90 |
    |         42 |                                            45787 |       0.92 |
    |         43 |                                            46164 |       0.92 |
    |         44 |                                            46557 |       0.93 |
    |         45 |                                            47038 |       0.94 |
    |         46 |                                            47337 |       0.95 |
    |         47 |                                            47724 |       0.95 |
    |         48 |                                            48047 |       0.96 |
    |         49 |                                            48320 |       0.97 |
    |         50 |                                            48499 |       0.97 |
    |         51 |                                            48697 |       0.97 |
    |         52 |                                            48929 |       0.98 |
    |         53 |                                            49046 |       0.98 |
    |         54 |                                            49173 |       0.98 |
    |         55 |                                            49356 |       0.99 |
    |         56 |                                            49412 |       0.99 |
    |         57 |                                            49518 |       0.99 |
    |         58 |                                            49570 |       0.99 |
    |         59 |                                            49680 |       0.99 |
    |         60 |                                            49730 |       0.99 |
    |         61 |                                            49780 |       1.00 |
    |         62 |                                            49807 |       1.00 |
    |         63 |                                            49823 |       1.00 |
    |         64 |                                            49860 |       1.00 |
    |         65 |                                            49883 |       1.00 |
    |         66 |                                            49931 |       1.00 |
    |         67 |                                            49942 |       1.00 |
    |         68 |                                            49927 |       1.00 |
    |         69 |                                            49941 |       1.00 |
    |         70 |                                            49963 |       1.00 |
    |         71 |                                            49968 |       1.00 |
    |         72 |                                            49971 |       1.00 |
    |         73 |                                            49978 |       1.00 |
    |         74 |                                            49981 |       1.00 |
    |         75 |                                            49987 |       1.00 |
    |         76 |                                            49984 |       1.00 |
    |         77 |                                            49989 |       1.00 |
    |         78 |                                            49996 |       1.00 |
    |         79 |                                            49997 |       1.00 |
    |         80 |                                            49999 |       1.00 |
    |         81 |                                            49998 |       1.00 |
    |         82 |                                            49999 |       1.00 |
    |         83 |                                            49999 |       1.00 |
    |         84 |                                            50000 |       1.00 |
    |         85 |                                            49999 |       1.00 |
    |         86 |                                            49999 |       1.00 |
    |         87 |                                            50000 |       1.00 |
    |         88 |                                            50000 |       1.00 |
    |         89 |                                            50000 |       1.00 |
    |         90 |                                            50000 |       1.00 |
    |         91 |                                            49999 |       1.00 |
    |         92 |                                            49999 |       1.00 |
    |         93 |                                            50000 |       1.00 |
    |         94 |                                            50000 |       1.00 |
    |         95 |                                            50000 |       1.00 |
    |         96 |                                            50000 |       1.00 |
    |         97 |                                            50000 |       1.00 |
    |         98 |                                            50000 |       1.00 |
    |         99 |                                            50000 |       1.00 |
    |        100 |                                            50000 |       1.00 |
 *
 *  Q5. 23
 *  The actual result was much smaller than the expected result.
 */

public class CodeCampTester {

    public static void main(String[] args) {
        final String newline = System.getProperty("line.separator");

        // test 1, hamming distance
        int[] h1 = {1};
        int[] h2 = {2};
        int expected = 1;
        int actual = CodeCamp.hammingDistance(h1, h2);
        System.out.println("Test 1 hamming distance: expected value: " + expected
                + ", actual value: " + actual);
        if (expected == actual) {
            System.out.println(" passed test 1, hamming distance");
        } else {
            System.out.println(" ***** FAILED ***** test 1, hamming distance");
        }

        // test 2, hamming distance
        h1 = new int[70000000];
        h2 = new int[70000000];
        expected = 0;
        actual = CodeCamp.hammingDistance(h1, h2);
        System.out.println(newline + "Test 2 hamming distance: expected value: " + expected
                + ", actual value: " + actual);
        if (expected == actual) {
            System.out.println(" passed test 2, hamming distance");
        } else {
            System.out.println(" ***** FAILED ***** test 2, hamming distance");
        }

        // test 3, is Permutation
        int[] a = new int[0];
        int[] b = new int[5];
        boolean expectedBool = false;
        boolean actualBool = CodeCamp.isPermutation(a, b);
        System.out.println(newline + "Test 3 isPermutation: expected value: " + expectedBool
                + ", actual value: " + actualBool);
        if (expectedBool == actualBool) {
            System.out.println(" passed test 3, isPermutation");
        } else {
            System.out.println(" ***** FAILED ***** test 3, isPermutation");
        }

        // test 4, is Permutation
        a = new int[100000];
        b = new int[100000];
        expectedBool = true;
        actualBool = CodeCamp.isPermutation(a, b);
        System.out.println(newline + "Test 4 isPermutation: expected value: " + expectedBool
                + ", actual value: " + actualBool);
        if (expectedBool == actualBool) {
            System.out.println(" passed test 4, isPermutation");
        } else {
            System.out.println(" ***** FAILED ***** test 4, isPermutation");
        }

        //test 5, mostVowels
        String[] arrayOfStrings = new String[10000];
        arrayOfStrings[999] = "banana";
        int expectedResult = 999;
        int actualResult = CodeCamp.mostVowels(arrayOfStrings);
        System.out.println(newline + "Test 5 mostVowels: expected result: " + expectedResult
                + ", actual result: " + actualResult);
        if (actualResult == expectedResult) {
            System.out.println("passed test 5, mostVowels");
        } else {
            System.out.println("***** FAILED ***** test 5, mostVowels");
        }

        //test 6, mostVowels
        arrayOfStrings = new String[] {"b"};
        expectedResult = 0;
        actualResult = CodeCamp.mostVowels(arrayOfStrings);
        System.out.println(newline + "Test 6 mostVowels: expected result: " + expectedResult
                + ", actual result: " + actualResult);
        if (actualResult == expectedResult) {
            System.out.println("passed test 6, mostVowels");
        } else {
            System.out.println("***** FAILED ***** test 6, mostVowels");
        }

        //test 7, sharedBirthdays
        int pairs = CodeCamp.sharedBirthdays(1, 10000);
        System.out.println(newline + "Test 7 shared birthdays: expected: 0, actual: " + pairs);
        int expectedShared = 0;
        if (pairs == expectedShared) {
            System.out.println("passed test 7, shared birthdays");
        } else {
            System.out.println("***** FAILED ***** test 7, shared birthdays");
        }

        //test 8, sharedBirthdays
        pairs = CodeCamp.sharedBirthdays(1000, 10);
        System.out.println(newline + "Test 8 shared birthdays: expected: "
                + "a value of 1 or more, actual: " + pairs);
        if (pairs > 0) {
            System.out.println("passed test 8, shared birthdays");
        } else {
            System.out.println("***** FAILED ***** test 8, shared birthdays");
        }

        //test 9, queensAreASafe
        char[][] board = { { 'q'}};

        expectedBool = true;
        actualBool = CodeCamp.queensAreSafe(board);
        System.out.println(newline + "Test 9 queensAreSafe: expected value: " + expectedBool
                + ", actual value: " + actualBool);
        if (expectedBool == actualBool) {
            System.out.println(" passed test 9, queensAreSafe");
        } else {
            System.out.println(" ***** FAILED ***** test 9, queensAreSafe");
        }

        //test 10, queensAreASafe
        board = board = new char[][] {{ 'q', 'q', 'q', 'q', 'q', 'q', 'q'},
                { 'q', 'q', 'q', 'q', 'q', 'q', 'q'},
                { 'q', 'q', 'q', 'q', 'q', 'q', 'q'},
                { 'q', 'q', 'q', 'q', 'q', 'q', 'q'},
                { 'q', 'q', 'q', 'q', 'q', 'q', 'q'},
                { 'q', 'q', 'q', 'q', 'q', 'q', 'q'},
                { 'q', 'q', 'q', 'q', 'q', 'q', 'q'}};

        expectedBool = false;
        actualBool = CodeCamp.queensAreSafe(board);
        System.out.println(newline + "Test 10 queensAreSafe: expected value: " + expectedBool
                + ", actual value: " + actualBool);
        if (expectedBool == actualBool) {
            System.out.println(" passed test 10, queensAreSafe");
        } else {
            System.out.println(" ***** FAILED ***** test 10, queensAreSafe");
        }

        //test 11, getValueOfMostValuablePlot
        int[][] city = new int[50][50];
        city[0][0] = 100;
        city[49][49] = 100;

        expected = 200;
        actual = CodeCamp.getValueOfMostValuablePlot(city);
        System.out.println(newline + "Test 11 getValueOfMostValuablePlot: expected value: "
                + expected + ", actual value: " + actual);
        if (expected == actual) {
            System.out.println(" passed test 11, getValueOfMostValuablePlot");
        } else {
            System.out.println(" ***** FAILED ***** test 11, getValueOfMostValuablePlot");
        }

        //test 12, getValueOfMostValuablePlot
        city = new int[1][1];

        expected = 0;
        actual = CodeCamp.getValueOfMostValuablePlot(city);
        System.out.println(newline + "Test 12 getValueOfMostValuablePlot: expected value: "
                + expected + ", actual value: " + actual);
        if (expected == actual) {
            System.out.println(" passed test 12, getValueOfMostValuablePlot");
        } else {
            System.out.println(" ***** FAILED ***** test 12, getValueOfMostValuablePlot");
        }

        // TODO: add your own tests here.

    } // end of main method

    // pre: list != null
    private static int[] intListToArray(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("list parameter may not be null.");
        }
        int[] result = new int[list.size()];
        int arrayIndex = 0;
        for (int x : list) {
            result[arrayIndex++] = x;
        }
        return result;
    }
}
