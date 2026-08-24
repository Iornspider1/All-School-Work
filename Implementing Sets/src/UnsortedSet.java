/*
 * UnsortedSet.java - CS 314 Assignment 7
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
 */


import java.util.Iterator;
import java.util.ArrayList;


/**
 * A simple implementation of an ISet.
 * Elements are not in any particular order.
 * Students are to implement methods that were not implemented in AbstractSet
 * and override methods that can be done more efficiently.
 * An ArrayList must be used as the internal storage container.
 *
 */
public class UnsortedSet<E> extends AbstractSet<E> {


    private ArrayList<E> myCon;


    /**
     * Create a new, empty UnsortedSet object.
     */
    public UnsortedSet() {
        myCon = new ArrayList<>();
    }


    /**
     * Big O: O(N)
     *
     * Add item to the set.
     *
     * pre: item != null
     *
     * @param item the item to be added to this set. item may not equal null.
     * @return true if this set is altered as a result of the operation, false
     *         otherwise.
     */
    public boolean add(E item) {
        // check preconditions
        if (item == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "add. item cannot be null.");
        }


        for (E value : myCon) {
            if (value.equals(item)) {
                return false;
            }
        }


        myCon.add(item);
        return true;
    }


    /**
     * Big O: O(1)
     *
     * Returns the number of items in this set.
     *
     * pre: none
     *
     * @return the number of items in this set
     */
    public int size() {
        return myCon.size();
    }


    /**
     * Big O: O(N^2)
     *
     * Compute the difference between this set and otherSet. Neither set shall be
     * altered as a result of this operation.
     *
     * pre: otherSet != null
     *
     * @param otherSet != null
     * @return a set that is the difference of this set and otherSet
     */
    public ISet<E> difference(ISet<E> otherSet) {
        // check preconditions
        if (otherSet == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "difference. otherSet cannot be null.");
        }


        ISet<E> result = new UnsortedSet<>();


        for (E value : myCon) {
            if (!otherSet.contains(value)) {
                result.add(value);
            }
        }


        return result;
    }


    /**
     * Big O: O(N^2)
     *
     * Create a new set that is the intersection of this set and otherSet. Neither
     * this set or otherSet are altered as a result of this operation.
     *
     * pre: otherSet != null
     *
     * post: returns a set that is the intersection of this set
     * and otherSet.
     *
     * @param otherSet != null
     * @return a set that is the intersection of this set and otherSet
     */
    public ISet<E> intersection(ISet<E> otherSet) {
        // check preconditions
        if (otherSet == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "difference. otherSet cannot be null.");
        }


        ISet<E> result = new UnsortedSet<>();


        for (E value : myCon) {
            if (otherSet.contains(value)) {
                result.add(value);
            }
        }


        return result;
    }


    /**
     * Big O: O(1)
     *
     * Return an Iterator object for the elements of this set.
     *
     * pre: none
     *
     * @return an Iterator object for the elements of this set
     */
    public Iterator<E> iterator() {
        Iterator<E> iterator = myCon.iterator();
        return iterator;
    }
}



