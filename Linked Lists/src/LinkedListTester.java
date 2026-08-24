/*
 * LinkedListTester.java - CS 314 Assignment 6
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name: Erik Buls
 * Email address: esb2445@my.utexas.edu
 * UTEID: esb2445
 */

/*
 * Experiment:
 * adding at end (seconds)
 *      ArrayList: N = 480000, total time:  0.2603 - O(1)
 *      LinkedList: N = 480000, total time:  0.3076 - O(1)
 *
 * adding at front (seconds)
 *      ArrayList: N = 32000, total time:  2.8721 - O(N)
 *      LinkedList: N = 160000, total time:  0.0779 - O(1)
 *
 * removing from front (seconds)
 *      ArrayList: N = 32000, total time:  2.6883 - O(N)
 *      LinkedList: N = 80000, total time:  0.0434 - O(1)
 *
 * getting random (seconds)
 *      ArrayList: N = 160000, total time:  0.3696 - O(1)
 *      LinkedList: N = 16000, total time:  6.9965 - O(N)
 *
 * getting all using iterator (seconds)
 *      ArrayList: N = 800000, total time:  0.0963 - O(1)
 *      LinkedList: N = 800000, total time:  0.2217 - O(N)
 *
 * getting all using method (seconds)
 *      ArrayList: N = 1600000, total time:  0.1636 - O(1)
 *      LinkedList: N = 16000, total time:  6.7518 - O(N)
 *
 *
 *      Based on the experiments above, the Linked List is more time efficient when
 * adding to the front and removing from the front. Otherwise, ArrayLists are much
 * more efficient when adding to the end, getting at random, and getting all using
 * its iterator and method.
 *
 *      The big O's can be calculated by looking at how time
 * to run increases. If time doubles when N doubles, then it is O(1). If time
 * quadruples when N doubles, then it is O(N). This is because the method is in
 * a loop that runs N times.
 */


import java.util.Iterator;

public class LinkedListTester {

    public static void main(String[] args) {

        LL314<String> list = new LL314<>();
        Object temp;

        // add
        System.out.println("Test 1: add");
        list.add("A");
        if (list.size() == 1 && list.get(0).equals("A")) {
            System.out.println("Passed test 1");
        } else {
            System.out.println("Failed test 1");
        }

        System.out.println("\nTest 2: add");
        list.add("B");
        if (list.size() == 2 && list.get(1).equals("B")) {
            System.out.println("Passed test 2");
        } else {
            System.out.println("Failed test 2");
        }

        // insert
        System.out.println("\nTest 3: insert");
        list.insert(0, "Z");
        if (list.get(0).equals("Z") && list.size() == 3) {
            System.out.println("Passed test 3");
        } else {
            System.out.println("Failed test 3");
        }

        System.out.println("\nTest 4: insert");
        list.insert(list.size(), "D");
        if (list.get(list.size() - 1).equals("D")) {
            System.out.println("Passed test 4");
        } else {
            System.out.println("Failed test 4");
        }

        // set
        System.out.println("\nTest 5: set");
        temp = list.set(0, "A");
        if (temp.equals("Z") && list.get(0).equals("A")) {
            System.out.println("Passed test 5");
        } else {
            System.out.println("Failed test 5");
        }

        System.out.println("\nTest 6: set");
        temp = list.set(list.size() - 1, "E");
        if (temp.equals("D") && list.get(list.size() - 1).equals("E")) {
            System.out.println("Passed test 6");
        } else {
            System.out.println("Failed test 6");
        }

        // get
        System.out.println("\nTest 7: get");
        if (list.get(1).equals("A")) {
            System.out.println("Passed test 7");
        } else {
            System.out.println("Failed test 7");
        }

        System.out.println("\nTest 8: get");
        if (list.get(list.size() - 1).equals("E")) {
            System.out.println("Passed test 8");
        } else {
            System.out.println("Failed test 8");
        }

        // remove(pos)
        System.out.println("\nTest 9: remove(pos)");
        temp = list.remove(0);
        if (temp.equals("A") && list.get(0).equals("A")) {
            System.out.println("Passed test 9");
        } else {
            System.out.println("Failed test 9");
        }

        System.out.println("\nTest 10: remove(pos)");
        list.makeEmpty();
        list.add("Only");
        temp = list.remove(0);
        if (temp.equals("Only") && list.size() == 0) {
            System.out.println("Passed test 10");
        } else {
            System.out.println("Failed test 10");
        }

        // remove(obj)
        list.add("A");
        list.add("B");
        System.out.println("\nTest 11: remove(obj)");
        if (list.remove("B") && list.size() == 1) {
            System.out.println("Passed test 11");
        } else {
            System.out.println("Failed test 11");
        }

        System.out.println("\nTest 12: remove(obj)");
        if (!list.remove("Z") && list.size() == 1) {
            System.out.println("Passed test 12");
        } else {
            System.out.println("Failed test 12");
        }

        // getSubList
        list.makeEmpty();
        list.add("A");
        list.add("B");
        list.add("C");
        System.out.println("\nTest 13: getSubList");
        IList<String> subListRes = list.getSubList(0, 3);
        if (subListRes.size() == 3 && subListRes.get(2).equals("C")) {
            System.out.println("Passed test 13");
        } else {
            System.out.println("Failed test 13");
        }

        System.out.println("\nTest 14: getSubList");
        subListRes = list.getSubList(1, 2);
        if (subListRes.size() == 1 && subListRes.get(0).equals("B")) {
            System.out.println("Passed test 14");
        } else {
            System.out.println("Failed test 14");
        }

        // size
        System.out.println("\nTest 15: size");
        list.makeEmpty();
        if (list.size() == 0) {
            System.out.println("Passed test 15");
        } else {
            System.out.println("Failed test 15");
        }

        System.out.println("\nTest 16: size");
        list.add("A");
        list.add("B");
        list.remove(0);
        if (list.size() == 1) {
            System.out.println("Passed test 16");
        } else {
            System.out.println("Failed test 16");
        }

        // indexOf(item)
        list.add("B");
        System.out.println("\nTest 17: indexOf");
        if (list.indexOf("B") == 0) {
            System.out.println("Passed test 17");
        } else {
            System.out.println("Failed test 17");
        }

        System.out.println("\nTest 18: indexOf");
        if (list.indexOf("Z") == -1) {
            System.out.println("Passed test 18");
        } else {
            System.out.println("Failed test 18");
        }

        // indexOf(item, pos)
        list.add("B"); // list is [B, B]
        System.out.println("\nTest 19: indexOf");
        if (list.indexOf("B", 1) == 1) {
            System.out.println("Passed test 19");
        } else {
            System.out.println("Failed test 19");
        }

        System.out.println("\nTest 20: indexOf");
        if (list.indexOf("B", 2) == -1) {
            System.out.println("Passed test 20");
        } else {
            System.out.println("Failed test 20");
        }

        // makeEmpty
        System.out.println("\nTest 21: makeEmpty");
        list.makeEmpty();
        if (list.size() == 0 && list.toString().equals("[]")) {
            System.out.println("Passed test 21");
        } else {
            System.out.println("Failed test 21");
        }

        System.out.println("\nTest 22: makeEmpty");
        list.makeEmpty();
        if (list.size() == 0) {
            System.out.println("Passed test 22");
        } else {
            System.out.println("Failed test 22");
        }

        // iterator.hasNext
        Iterator<String> it = list.iterator();
        System.out.println("\nTest 23: iterator.hasNext");
        if (!it.hasNext()) {
            System.out.println("Passed test 23");
        } else {
            System.out.println("Failed test 23");
        }

        list.add("A");
        it = list.iterator();
        System.out.println("\nTest 24: iterator.hasNext");
        if (it.hasNext()) {
            System.out.println("Passed test 24");
        } else {
            System.out.println("Failed test 24");
        }

        // iterator.next
        System.out.println("\nTest 25: iterator.next");
        if (it.next().equals("A")) {
            System.out.println("Passed test 25");
        } else {
            System.out.println("Failed test 25");
        }

        list.add("B");
        it = list.iterator();
        it.next();
        System.out.println("\nTest 26: iterator.next");
        if (it.next().equals("B")) {
            System.out.println("Passed test 26");
        } else {
            System.out.println("Failed test 26");
        }

        // iterator.remove
        it = list.iterator();
        it.next();
        it.remove();
        System.out.println("\nTest 27: iterator.remove");
        if (list.size() == 1 && list.get(0).equals("B")) {
            System.out.println("Passed test 27");
        } else {
            System.out.println("Failed test 27");
        }

        it = list.iterator();
        it.next();
        it.remove();
        System.out.println("\nTest 28: iterator.remove");
        if (list.size() == 0) {
            System.out.println("Passed test 28");
        } else {
            System.out.println("Failed test 28");
        }

        // removeRange
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        System.out.println("\nTest 29: removeRange");
        list.removeRange(0, 4);
        if (list.size() == 0) {
            System.out.println("Passed test 29");
        } else {
            System.out.println("Failed test 29");
        }

        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        System.out.println("\nTest 30: removeRange");
        list.removeRange(1, 3); // removes B, C
        if (list.size() == 2 && list.get(1).equals("D")) {
            System.out.println("Passed test 30");
        } else {
            System.out.println("Failed test 30");
        }

        // toString
        list.makeEmpty();
        System.out.println("\nTest 31: toString");
        if (list.toString().equals("[]")) {
            System.out.println("Passed test 31");
        } else {
            System.out.println("Failed test 31");
        }

        list.add("A");
        System.out.println("\nTest 32: toString");
        if (list.toString().equals("[A]")) {
            System.out.println("Passed test 32");
        } else {
            System.out.println("Failed test 32");
        }

        // equals
        LL314<String> other = new LL314<>();
        System.out.println("\nTest 33: equals");
        if (!list.equals(other)) {
            System.out.println("Passed test 33");
        } else {
            System.out.println("Failed test 33");
        }

        list.makeEmpty();
        System.out.println("\nTest 34: equals");
        if (list.equals(other)) {
            System.out.println("Passed test 34");
        } else {
            System.out.println("Failed test 34");
        }

        // addFirst
        list.makeEmpty();
        System.out.println("\nTest 35: addFirst");
        list.addFirst("B");
        if (list.size() == 1 && list.get(0).equals("B")) {
            System.out.println("Passed test 35");
        } else {
            System.out.println("Failed test 35");
        }

        System.out.println("\nTest 36: addFirst");
        list.addFirst("A");
        if (list.get(0).equals("A") && list.get(1).equals("B")) {
            System.out.println("Passed test 36");
        } else {
            System.out.println("Failed test 36");
        }

        // addLast
        System.out.println("\nTest 37: addLast");
        list.addLast("C");
        if (list.get(2).equals("C")) {
            System.out.println("Passed test 37");
        } else {
            System.out.println("Failed test 37");
        }

        list.makeEmpty();
        System.out.println("\nTest 38: addLast");
        list.addLast("A");
        if (list.size() == 1 && list.get(0).equals("A")) {
            System.out.println("Passed test 38");
        } else {
            System.out.println("Failed test 38");
        }

        // removeFirst
        System.out.println("\nTest 39: removeFirst");
        temp = list.removeFirst();
        if (temp.equals("A") && list.size() == 0) {
            System.out.println("Passed test 39");
        } else {
            System.out.println("Failed test 39");
        }

        list.add("A");
        list.add("B");
        System.out.println("\nTest 40: removeFirst");
        temp = list.removeFirst();
        if (temp.equals("A") && list.get(0).equals("B")) {
            System.out.println("Passed test 40");
        } else {
            System.out.println("Failed test 40");
        }

        // removeLast
        System.out.println("\nTest 41: removeLast");
        temp = list.removeLast();
        if (temp.equals("B") && list.size() == 0) {
            System.out.println("Passed test 41");
        } else {
            System.out.println("Failed test 41");
        }

        list.add("A");
        list.add("B");
        System.out.println("\nTest 42: removeLast");
        temp = list.removeLast();
        if (temp.equals("B") && list.size() == 1) {
            System.out.println("Passed test 42");
        } else {
            System.out.println("Failed test 42");
        }

    }
}