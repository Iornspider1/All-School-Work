/*
 * SortedSet.java - CS 314 Assignment 7
 *
 * By signing my/our name(s) below, I/we affirm that this assignment is my/our
 * own work. I/we have neither given nor received unauthorized assistance on
 * this assignment.
 *
 * Name 1: Aryan Rajpal
 * Email address 1: rajpalaryan8@gmail.com
 * UTEID 1: ar84753
 *
 * Name 2: Erik Buls
 * Email address 2: esb2445@my.utexas.edu
 * UTEID 2: esb2445
 *
 * Sources: Merge Sort and Binary Search Slides
 */


import java.util.ArrayList;
import java.util.Iterator;


/**
 * In this implementation of the ISet interface the elements in the Set are
 * maintained in ascending order.
 *
 * The data type for E must be a type that implements Comparable.
 *
 * Implement methods that were not implemented in AbstractSet
 * and override methods that can be done more efficiently. An ArrayList must
 * be used as the internal storage container. For methods involving two set,
 * if that method can be done more efficiently if the other set is also a
 * SortedSet, then do so.
 */
public class SortedSet<E extends Comparable<? super E>> extends AbstractSet<E> {


    private ArrayList<E> myCon;


    /**
     * Create a new, empty SortedSet object.
     */
    public SortedSet() {
        myCon = new ArrayList<E>();
    }


    /**
     * Big O: O(N * log(N))
     *
     * Create a new SortedSet object using the elements of another ISet.
     *
     * @param other != null
     */
    public SortedSet(ISet<E> other) {
        // check preconditions
        if (other == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "SortedSet constructor. other cannot be null.");
        }


        addAll(other);
        mergeSort(myCon);
    }


    /**
     * Return the smallest element in this SortedSet.
     * pre: size() != 0
     *
     * @return the smallest element in this SortedSet.
     */
    public E min() {
        // check preconditions
        if (size() == 0) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "min. Set size cannot be 0.");
        }


        return myCon.get(0);
    }


    /**
     * Return the largest element in this SortedSet.
     * pre: size() != 0
     *
     * @return the largest element in this SortedSet.
     */
    public E max() {
        // check preconditions
        if (size() == 0) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "max. Set size cannot be 0.");
        }


        return myCon.get(size() - 1);
    }


    /**
     * Big O: O(N)
     *
     * Add item to the set.
     *
     * pre: item != null
     *
     * @param item the item to be added to this set.
     * @return true if this set changed as a result of this operation,
     *         false otherwise.
     */
    public boolean add(E item) {
        // check preconditions
        if (item == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "add. item cannot be null.");
        }


        int low = 0;
        int high = myCon.size() - 1;
        while (low <= high) {
            int mid = low + ((high - low) / 2);
            E middleVal = myCon.get(mid);
            if (middleVal.compareTo(item) == 0) {
                return false;
            } else if (middleVal.compareTo(item) > 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        myCon.add(low, item);
        return true;
    }


    /**
     * Big O: O(N)
     *
     * Add all elements of otherSet that are not already present in this set to this
     * set.
     *
     * pre: otherSet != null
     *
     * @param otherSet stores the set being added to this set.
     * @return true if this set is altered as a result of this operation, false
     *         otherwise.
     */
    public boolean addAll(ISet<E> otherSet) {
        // check preconditions
        if (otherSet == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "addAll. otherSet cannot be null.");
        }


        if (otherSet instanceof SortedSet) {
            ArrayList<E> otherCon = ((SortedSet<E>) otherSet).myCon;
            int oldSize = myCon.size();
            myCon = mergeSets(myCon, otherCon);
            return myCon.size() != oldSize;
        }
        return super.addAll(otherSet);
    }


    /**
     * Big 0: O(N)
     *
     * Make this set empty.
     *
     * pre: none
     * post: size() == 0
     */
    public void clear() {
        myCon.clear();
    }


    /**
     * Big O: O(log(N))
     *
     * Check if item is in this set.
     *
     * pre: item != null
     *
     * @param item element whose presence is being checked.
     * @return true if item is in this set, false otherwise.
     */
    public boolean contains(E item) {
        // check preconditions
        if (item == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "contains. other cannot be null.");
        }


        int low = 0;
        int high = myCon.size() - 1;
        while (low <= high) {
            int mid = low + ((high - low) / 2);
            E middleVal = myCon.get(mid);
            int compared = middleVal.compareTo(item);
            if (compared == 0) {
                return true;
            } else if (compared > 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return false;
    }


    /**
     * Big O: O(N)
     *
     * Check if all elements in otherSet are in this set.
     *
     * pre: otherSet != null
     *
     * @param otherSet stores the set whose presence is being checked
     * @return true if all elements of otherSet are in this set, false otherwise.
     */
    public boolean containsAll(ISet<E> otherSet) {
        if (otherSet == null) {
            throw new IllegalArgumentException("otherSet cannot be null.");
        }


        if (otherSet instanceof SortedSet) {
            ArrayList<?> otherCon = ((SortedSet<?>) otherSet).myCon;


            if (otherCon.isEmpty()) {
                return true;
            }


            if (this.myCon.isEmpty()) {
                return false;
            }


            if (!myCon.get(0).getClass().equals(otherCon.get(0).getClass())) {
                return false;
            }


            int i = 0;
            int j = 0;


            while (i < myCon.size() && j < otherCon.size()) {
                Comparable itemThis = myCon.get(i);
                Object itemOther = otherCon.get(j);


                int compared = itemThis.compareTo(itemOther);


                if (compared == 0) {
                    i++;
                    j++;
                } else if (compared < 0) {
                    i++;
                } else {
                    return false;
                }
            }
            return j == otherCon.size();
        }


        return super.containsAll(otherSet);
    }


    /**
     * Big O: O(N)
     *
     * Compute the difference between this set and otherSet (the elements that are
     * in this set but not in otherSet). Neither set shall be altered as a result of
     * this operation.
     *
     * pre: otherSet != null
     *
     * @param otherSet stores the set that is being differentiated.
     * @return a new set that is the difference between this set and otherSet.
     */
    public ISet<E> difference(ISet<E> otherSet) {
        // check preconditions
        if (otherSet == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "difference. otherSet cannot be null.");
        }


        SortedSet<E> otherSortedSet;
        if (!(otherSet instanceof SortedSet<?>)) {
            otherSortedSet = new SortedSet<>(otherSet);
        } else {
            otherSortedSet = (SortedSet<E>) otherSet;
        }


        SortedSet<E> result = new SortedSet<>();


        ArrayList<E> otherCon = (otherSortedSet).myCon;
        int i = 0, j = 0;
        while (i < myCon.size() && j < otherCon.size()) {
            int compared = myCon.get(i).compareTo((otherCon.get(j)));
            if (compared == 0) {
                i++;
                j++;
            } else if (compared < 0) {
                result.myCon.add(myCon.get(i));
                i++;
            } else {
                j++;
            }
        }


        while (i < myCon.size()) {
            result.myCon.add(myCon.get(i));
            i++;
        }
        return result;
    }


    /**
     * Big O: O(N)
     *
     * Compute the intersection between this set and otherSet (the elements that
     * are in this set and in otherSet). Neither set shall be altered as a result of
     * this operation.
     *
     * pre: otherSet != null
     *
     * @param otherSet stores the set that is being intersected.
     * @return a new set that is the intersection between this set and otherSet.
     */
    public ISet<E> intersection(ISet<E> otherSet) {
        if (otherSet == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "difference. otherSet cannot be null.");
        }


        SortedSet<E> otherSortedSet;
        if (!(otherSet instanceof SortedSet<?>)) {
            otherSortedSet = new SortedSet<>(otherSet);
        } else {
            otherSortedSet = (SortedSet<E>) otherSet;
        }


        SortedSet<E> result = new SortedSet<>();


        ArrayList<E> otherCon = (otherSortedSet).myCon;
        int i = 0;
        int j = 0;
        while (i < myCon.size() && j < otherCon.size()) {
            int compared = myCon.get(i).compareTo((otherCon.get(j)));
            if (compared == 0) {
                result.myCon.add(myCon.get(i));
                i++;
                j++;
            } else if (compared < 0) {
                i++;
            } else {
                j++;
            }
        }
        return result;
    }


    /**
     * Big O: O(1)
     *
     * Returns an Iterator object for the elements of this set.
     *
     * @return An Iterator object for the elements of this set.
     */
    public Iterator<E> iterator() {
        return myCon.iterator();
    }


    /**
     * Big O: O(1)
     *
     * Return the number of elements of this set.
     * pre: none
     *
     * @return the number of items in this set.
     */
    public int size() {
        return myCon.size();
    }


    /**
     * Returns a new set storing the merging the two provided sets.
     * Both input sets stay unchanged.
     *
     * @param left  the first set to merge
     * @param right the second set to merge
     * @return a new Set containing all unique elements from both inputs
     */
    private ArrayList<E> mergeSets(ArrayList<E> left, ArrayList<E> right) {
        ArrayList<E> result = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            int compared = left.get(i).compareTo(right.get(j));
            if (compared > 0) {
                result.add(right.get(j));
                j++;
            } else {
                result.add(left.get(i));
                i++;
                if (compared == 0) {
                    j++;
                }
            }
        }
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }
        return result;
    }


    /**
     * Initiates the merge sort process on the inputted list.
     *
     * @param con stores the ArrayList to be sorted
     */
    private void mergeSort(ArrayList<E> con) {
        ArrayList<E> temp = new ArrayList<>(con.size());
        for (int i = 0; i < con.size(); i++) {
            temp.add(null);
        }


        sort(con, temp, 0, con.size() - 1);
    }


    /**
     * Recursively divides the list into halves and merges them together after.
     *
     * @param con  stores the list being sorted
     * @param temp stores temporary buffer used for merging
     * @param low  stores the starting index of the current sub-section
     * @param high stores the ending index of the current sub-section
     */
    private void sort(ArrayList<E> con, ArrayList<E> temp, int low, int high) {
        if (low < high) {
            int center = low + ((high - low) / 2);
            sort(con, temp, low, center);
            sort(con, temp, center + 1, high);
            merge(con, temp, low, center + 1, high);
        }
    }


    /**
     * Merges two sorted sub-sections of the list into a single
     * sorted section.
     *
     * @param con      stores the list containing the sub-sections
     * @param temp     stores temporary buffer used to store merged elements
     * @param leftPos  stores starting index of the left sub-section
     * @param rightPos stores starting index of the right sub-section
     * @param rightEnd stores ending index of the right sub-section
     */
    private void merge(ArrayList<E> con, ArrayList<E> temp, int leftPos, int rightPos,
                       int rightEnd) {
        int leftEnd = rightPos - 1;
        int tempPos = leftPos;
        int numElements = rightEnd - leftPos + 1;
        // main loop
        while (leftPos <= leftEnd && rightPos <= rightEnd) {
            if (con.get(leftPos).compareTo(con.get(rightPos)) <= 0) {
                temp.set(tempPos, con.get(leftPos));
                leftPos++;
            } else {
                temp.set(tempPos, con.get(rightPos));
                rightPos++;
            }
            tempPos++;
        }
        // copy rest of left half
        while (leftPos <= leftEnd) {
            temp.set(tempPos, con.get(leftPos));
            tempPos++;
            leftPos++;
        }
        // copy rest of right half
        while (rightPos <= rightEnd) {
            temp.set(tempPos, con.get(rightPos));
            tempPos++;
            rightPos++;
        }
        // Copy temp back into data
        for (int i = 0; i < numElements; i++, rightEnd--)
            con.set(rightEnd, temp.get(rightEnd));


    }


}



