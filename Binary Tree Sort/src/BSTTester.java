/*
 * BSTTester.java - CS 314 Assignment 8
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name: Erik Buls
 * Email address: esb2445@my.utexas.edu
 * UTEID: esb2445
 *
 *
 * Experiment 1:
 * BST:
 * N: 1000
 * Average Time: 2.2792980000000003E-4
 * Average Height: 21
 * Average Size: 1000
 *
 * N: 2000
 * Average Time: 4.6855010000000007E-4
 * Average Height: 23
 * Average Size: 2000
 *
 * N: 4000
 * Average Time: 6.676998E-4
 * Average Height: 27
 * Average Size: 4000
 *
 * N: 8000
 * Average Time: 0.0010162599
 * Average Height: 29
 * Average Size: 8000
 *
 * N: 16000
 * Average Time: 0.0020993098
 * Average Height: 31
 * Average Size: 15999
 *
 * N: 32000
 * Average Time: 0.0043497403
 * Average Height: 34
 * Average Size: 31999
 *
 * N: 64000
 * Average Time: 0.010248210000000002
 * Average Height: 38
 * Average Size: 63999
 *
 *N: 128000
 * Average Time: 0.0227571201
 * Average Height: 40
 * Average Size: 127997
 *
 * N: 256000
 * Average Time: 0.0656696799
 * Average Height: 42
 * Average Size: 255991
 *
 * N: 512000
 * Average Time: 0.1700606399
 * Average Height: 46
 * Average Size: 511969
 *
 * N: 1024000
 * Average Time: 0.5192314098999999
 * Average Height: 50
 * Average Size: 1023875
 *
 *
 * For any value of N, the minimum possible tree height would be Log(N).
 * This is because a parent node contains up to two children nodes,
 * making the height Log(N).
 *
 *
 * TreeSet:
 * N: 1000
 * Average Time: 3.5837E-4
 *
 * N: 2000
 * Average Time: 2.514702E-4
 *
 * N: 4000
 * Average Time: 4.6069000000000004E-4
 *
 * N: 8000
 * Average Time: 8.543699999999999E-4
 *
 * N: 16000
 * Average Time: 0.0017926503999999995
 *
 * N: 32000
 * Average Time: 0.0040267398
 *
 * N: 64000
 * Average Time: 0.010207559900000001
 *
 * N: 128000
 * Average Time: 0.024773349899999998
 *
 * N: 256000
 * Average Time: 0.06229348980000001
 *
 * N: 512000
 * Average Time: 0.15373736
 *
 * N: 1024000
 * Average Time: 0.47072825009999997
 *
 *
 * The TreeSet takes a little less time than my BinarySearchTree.
 * This could be because they have different base cases, or use iteration
 * instead of recursion on some of their methods, therefore reducing the time
 * it takes.
 *
 *
 * Experiment 2:
 * BST:
 * N: 1000
 * Average Time: 0.0010447501
 * Average Height: 1000
 * Average Size: 1000
 *
 * N: 2000
 * Average Time: 0.00213244
 * Average Height: 2000
 * Average Size: 2000
 *
 * N: 4000
 * Average Time: 0.0083419598
 * Average Height: 4000
 * Average Size: 4000
 *
 * N: 8000
 * Average Time: 0.03301384
 * Average Height: 8000
 * Average Size: 8000
 *
 * N: 16000
 * Average Time: 0.13073865999999998
 * Average Height: 16000
 * Average Size: 16000
 *
 * N: 32000
 * Average Time: 0.5328468001
 * Average Height: 32000
 * Average Size: 32000
 *
 * N: 64000
 * Average Time: 2.1171681898
 * Average Height: 64000
 * Average Size: 64000
 *
 *
 * Since it takes (average time) * 4 to get the next average time, I believe
 * it will take the following amount of time:
 * N = 128000: 8.4686727592
 * N = 256000: 33.8746910368
 * N = 512000: 135.498764147
 *
 * TreeSet:
 * N: 1000
 * Average Time: 2.1927E-4
 *
 * N: 2000
 * Average Time: 1.4481000000000002E-4
 *
 * N: 4000
 * Average Time: 1.4977000000000002E-4
 *
 * N: 8000
 * Average Time: 3.1075E-4
 *
 * N: 16000
 * Average Time: 6.039699999999999E-4
 *
 * N: 32000
 * Average Time: 0.0012219899999999998
 *
 * N: 64000
 * Average Time: 0.0027265400000000004
 *
 *
 * When inserting in sorted order, the BST is way slower than the TreeSet.
 * This must be because the TreeSet has a way to bypass the worst case that our
 * BST doesn't have. The worst case is that the elements added are already sorted.
 * I think the TreeSet updates the tree to become a balanced tree to make sure
 * it is no longer degenerate.
 */


import java.util.ArrayList;

/**
 * Some test cases for CS314 Binary Search Tree assignment.
 *
 */
public class BSTTester {

    /**
     * The main method runs the tests.
     * @param args Not used
     */
    public static void main(String[] args) {
        BinarySearchTree<String> t = new BinarySearchTree<>();
        //add
        //Test 1
        showTestResults(t.add("apple") == true, 1);

        t = new BinarySearchTree<>();
        t.add("apple");
        //Test 2
        showTestResults(t.add("apple") == false && t.size() == 1, 2);

        //iterativeAdd
        t = new BinarySearchTree<>();
        t.iterativeAdd("banana");
        //Test 3
        showTestResults(t.size() == 1 && t.isPresent("banana"), 3);

        t = new BinarySearchTree<>();
        t.iterativeAdd("cherry");
        //Test 4
        showTestResults(t.iterativeAdd("cherry") == false && t.size() == 1, 4);

        //remove
        t = new BinarySearchTree<>();
        t.add("apple");
        //Test 5
        showTestResults(t.remove("apple") == true && t.size() == 0 && t.height() == -1, 5);

        t = new BinarySearchTree<>();
        t.add("mango"); t.add("cherry"); t.add("peach");
        t.add("apple"); t.add("date");
        t.remove("cherry");
        ArrayList<String> expectedRemove = new ArrayList<>();
        expectedRemove.add("apple"); expectedRemove.add("date");
        expectedRemove.add("mango"); expectedRemove.add("peach");
        //Test 6
        showTestResults(t.getAll().equals(expectedRemove), 6);

        //isPresent
        t = new BinarySearchTree<>();
        //Test 7
        showTestResults(t.isPresent("fig") == false, 7);

        t = new BinarySearchTree<>();
        t.add("mango"); t.add("apple"); t.add("peach");
        //Test 8
        showTestResults(t.isPresent("mango") == true, 8);

        //size
        t = new BinarySearchTree<>();
        //Test 9
        showTestResults(t.size() == 0, 9);

        t = new BinarySearchTree<>();
        t.add("apple"); t.add("banana"); t.add("cherry");
        t.remove("apple"); t.remove("banana"); t.remove("cherry");
        //Test 10
        showTestResults(t.size() == 0, 10);

        //height
        t = new BinarySearchTree<>();
        t.add("apple"); t.add("banana"); t.add("cherry");
        t.add("date"); t.add("elderberry");
        //Test 11
        showTestResults(t.height() == 4, 11);

        t.remove("elderberry");
        //Test 12
        showTestResults(t.height() == 3, 12);

        //getAll
        t = new BinarySearchTree<>();
        //Test 13
        showTestResults(t.getAll().equals(new ArrayList<String>()), 13);

        t = new BinarySearchTree<>();
        t.add("kiwi");
        ArrayList<String> singleList = new ArrayList<>();
        singleList.add("kiwi");
        //Test 14
        showTestResults(t.getAll().equals(singleList), 14);

        //max
        t = new BinarySearchTree<>();
        t.add("fig");
        //Test 15
        showTestResults(t.max().equals("fig"), 15);

        t = new BinarySearchTree<>();
        t.add("mango"); t.add("cherry"); t.add("peach");
        t.add("orange"); t.add("watermelon");
        t.remove("watermelon");
        //Test 16
        showTestResults(t.max().equals("peach"), 16);

        //min
        t = new BinarySearchTree<>();
        t.add("plum");
        //Test 17
        showTestResults(t.min().equals("plum"), 17);

        t = new BinarySearchTree<>();
        t.add("mango"); t.add("cherry"); t.add("peach");
        t.add("apple"); t.add("date");
        t.remove("apple");
        //Test 18
        showTestResults(t.min().equals("cherry"), 18);

        //get
        t = new BinarySearchTree<>();
        t.add("mango"); t.add("apple"); t.add("peach");
        t.add("cherry"); t.add("orange");
        //Test 19
        showTestResults(t.get(0).equals("apple"), 19);

        //Test 20
        showTestResults(t.get(t.size() - 1).equals("peach"), 20);

        //getAllLessThan
        t = new BinarySearchTree<>();
        t.add("cherry"); t.add("mango"); t.add("peach");
        //Test 21
        showTestResults(t.getAllLessThan("apple").equals(new ArrayList<String>()), 21);

        ArrayList<String> lessThanMango = new ArrayList<>();
        lessThanMango.add("cherry");
        //Test 22
        showTestResults(t.getAllLessThan("mango").equals(lessThanMango), 22);

        //getAllGreaterThan
        t = new BinarySearchTree<>();
        t.add("cherry"); t.add("mango"); t.add("peach");
        //Test 23
        showTestResults(t.getAllGreaterThan("watermelon").equals(new ArrayList<String>()), 23);

        ArrayList<String> greaterThanMango = new ArrayList<>();
        greaterThanMango.add("peach");
        //Test 24
        showTestResults(t.getAllGreaterThan("mango").equals(greaterThanMango), 24);

        //numNodesAtDepth
        t = new BinarySearchTree<>();
        t.add("mango"); t.add("cherry"); t.add("peach");
        t.add("apple"); t.add("date");
        //Test 25
        showTestResults(t.numNodesAtDepth(0) == 1, 25);

        //Test 26
        showTestResults(t.numNodesAtDepth(5) == 0, 26);
    }

//    public static void experiments(){
//        for(int z = 0; z < 11; z++){
//            int n = 1000 * ((int) Math.pow(2, z));
//            double avgTime = 0;
//            Stopwatch sw = new Stopwatch();
//            for(int j = 0; j < 6; j++){
//                TreeSet b = new TreeSet();
//                sw.start();
//                for(int i = 0; i < n; i++) {
//                    b.add(new Integer(i));
//                }
//                sw.stop();
//                avgTime += sw.time();
//            }
//            System.out.println("* N: " + n);
//            System.out.println("* Average Time: " + avgTime/10);
//            System.out.println("* ");
//        }
//    }

    private static void showTestResults(boolean passed, int testNum) {
        if (passed) {
            System.out.println("Test " + testNum + " passed.");
        } else {
            System.out.println("TEST " + testNum + " FAILED.");
        }
    }
}