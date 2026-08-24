/*
 * AbstractSet.java - CS 314 Assignment 7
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


/**
 * Students are to complete this class.
 * Students should implement as many methods as they can using the Iterator
 * from the iterator method and the other methods.
 */
public abstract class AbstractSet<E> implements ISet<E> {


    /**
     * Return a String version of this set.
     * Format is (e1, e2, ... en)
     *
     * @return A String version of this set.
     */
    public String toString() {
        StringBuilder result = new StringBuilder();
        String seperator = ", ";
        result.append("(");


        Iterator<E> it = this.iterator();
        while (it.hasNext()) {
            result.append(it.next());
            result.append(seperator);
        }


        // get rid of extra separator
        if (this.size() > 0) {
            result.setLength(result.length() - seperator.length());
        }


        result.append(")");
        return result.toString();
    }


    /**
     * Big O: O(N^2)
     *
     * Add all elements of otherSet that are not already present in this set to this
     * set.
     *
     * pre: otherSet != null
     *
     * @param otherSet != null
     * @return true if this set is altered as a result of this operation, false
     *         otherwise.
     */
    public boolean addAll(ISet<E> otherSet) {
        // check preconditions
        if (otherSet == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "addAll. otherSet cannot be null.");
        }


        int initialSize = this.size();


        for (E otherValue : otherSet) {
            this.add(otherValue);
        }


        return initialSize != this.size();
    }


    /**
     * Big 0: 0(N)
     *
     * Make this set empty.
     *
     * pre: none
     * post: size() == 0
     */
    public void clear() {
        Iterator<E> it = this.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }


    /**
     * Big O: O(N)
     *
     * Check if item is in this set.
     *
     * pre: item != null
     *
     * @param item element whose presence is being tested.
     *             Item may not equal null.
     * @return true if item is in this set, false otherwise
     */
    public boolean contains(E item) {
        // check preconditions
        if (item == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "contains. item cannot be null.");
        }


        for (E val : this) {
            if (val.equals(item)) {
                return true;
            }
        }


        return false;
    }


    /**
     * Big O: O(N^2)
     *
     * Check if all elements in otherSet are in this set.
     *
     * pre: otherSet != null
     *
     * @param otherSet != null
     * @return true if all elements of otherSet are in this set, false otherwise
     */
    public boolean containsAll(ISet<E> otherSet) {
        // check preconditions
        if (otherSet == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "containsAll. otherSet cannot be null.");
        }


        for (E e : otherSet) {
            if (!(contains(e))) {
                return false;
            }
        }
        return true;
    }


    /**
     * Big O: O(N^2)
     *
     * Compute the union between this set and otherSet (the elements in this set or
     * in otherSet). Neither set shall be altered as a result of this operation.
     *
     * pre: otherSet != null
     *
     * @param otherSet != null
     * @return a new set that is the union between this set and otherSet.
     */
    public ISet<E> union(ISet<E> otherSet) {
        // check preconditions
        if (otherSet == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "union. otherSet cannot be null.");
        }


        ISet<E> result = this.intersection(this);


        result.addAll(this);
        result.addAll(otherSet);


        return result;
    }


    /**
     * Big O: O(N^2)
     *
     * Determine if this set is equal to other. Two sets are equal if they have
     * exactly the same elements, regardless of order.
     *
     * pre: none
     *
     * @param other the object to compare to this set
     * @return true if other is an instance of ISet and has the same elements as
     *         this set, false otherwise
     */
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }


        if (!(other instanceof ISet)) {
            return false;
        }


        ISet<?> otherSet = (ISet<?>) other;


        if (this.size() != otherSet.size()) {
            return false;
        }


        for (Object otherVal : otherSet) {
            boolean found = false;
            Iterator<E> it = this.iterator();


            while (!found && it.hasNext()) {
                if (it.next().equals(otherVal)) {
                    found = true;
                }
            }


            if (!found) {
                return false;
            }
        }
        return true;
    }


    /**
     * Big O: O(N)
     *
     * Remove item from set, if it is present.
     *
     * pre: item != null
     *
     * @param item the item to remove from the set. item may not equal null.
     * @return true if this set is altered as a result of this operation, false
     *         otherwise
     */
    public boolean remove(E item) {
        // check preconditions
        if (item == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "remove. item cannot be null.");
        }


        Iterator<E> it = this.iterator();


        while (it.hasNext()) {
            if (it.next().equals(item)) {
                it.remove();
                return true;
            }
        }


        return false;
    }


    /**
     * Big O: O(N)
     *
     * Return the number of elements of this set.
     * pre: none
     *
     * @return the number of items in this set
     */
    public int size() {
        int count = 0;


        for (E val : this) {
            count++;
        }


        return count;
    }


    /**
     * Return an Iterator object for the elements of this set.
     *
     * pre: none
     *
     * @return an Iterator object for the elements of this set
     */
    public abstract Iterator<E> iterator();


    /**
     * Add an item to this set.
     *
     * item != null
     *
     * @param item the item to be added to this set. item may not equal null.
     * @return true if this set changed as a result of this operation,
     *         false otherwise.
     */
    public abstract boolean add(E item);


    /**
     * Create a new set that is the difference of this set and otherSet.
     * Return an ISet of elements that are in this Set but not in otherSet.
     * Also called the relative complement. Neither this set or otherSet are altered
     * as a result of this operation.
     *
     * pre: otherSet != null
     * post: returns a set that is the difference of this set and otherSet.
     *
     * @param otherSet != null
     * @return a set that is the difference of this set and otherSet
     */
    public abstract ISet<E> difference(ISet<E> otherSet);


    /**
     * Create a new set that is the intersection of this set and otherSet. Neither
     * this set or otherSet are altered as a result of this operation.
     *
     * pre: otherSet != null
     * post: returns a set that is the intersection of this set and otherSet.
     *
     * @param otherSet != null
     * @return a set that is the intersection of this set and otherSet
     */
    public abstract ISet<E> intersection(ISet<E> otherSet);
}



