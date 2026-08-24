/*
 * LL314.java - CS 314 Assignment 6
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name: Erik Buls
 * Email address: esb2445@my.utexas.edu
 * UTEID: esb2445
 *
 *  Citations: Linked Lists Lecture PDF
 */

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LL314<E> implements IList<E>{

    //stores the first node in the list
    private DoubleListNode<E> first;
    //stores the last node in the list
    private DoubleListNode<E> last;
    //stores the size of the list
    private int size;


    public LL314(){
        first = null;
        last = null;
        size = 0;
    }

    /**
     * This method adds the data item to the end of the list. This method has the precondition
     * that item cannot be equal to null
     *
     * pre: item != null
     *
     * @param item the data to be added to the end of this list
     */
    public void add(E item){
        if (item == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "add. item cannot be null.");
        }

        DoubleListNode<E> newNode = new DoubleListNode<>(null, item, null);
        if(size == 0){
            first = newNode;
        } else {
            newNode.prev = last;
            last.next = newNode;
        }
        last = newNode;
        size++;
    }

    /**
     * This method inserts the data item at index pos within the list. This method has the
     * preconditions that pos must be from 0 to the size of the list (inclusive) and that item
     * cannot be equal to null.
     *
     * pre: item != null, 0 <= pos <= size
     *
     * @param pos the position to insert the data at in the list
     * @param item the data to add to the list
     */
    public void insert(int pos, E item){
        if (item == null || pos < 0 || pos > size) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "insert. item cannot be null and pos must be between 0 and the " +
                    "size of the list inclusive.");
        }

        if(pos == size){
            add(item);
        } else if(pos == 0) {
            addFirst(item);
        } else {
            DoubleListNode<E> temp = getNode(pos);
            DoubleListNode<E> newNode = new DoubleListNode<>(temp.prev, item, temp);
            temp.prev.next = newNode;
            temp.prev = newNode;
            size++;
        }
    }

    /**
     * Gets the node at the position inputted
     *
     * pre: 0 <= pos < size
     *
     * @param pos stores the position of the requested node
     * @return node at the position
     */
    private DoubleListNode<E> getNode(int pos){
        if (pos < 0 || pos >= size) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "getNode. pos must be between 0 inclusive" +
                    " and the size of the list exclusive.");
        }

        DoubleListNode<E> temp;
        int mid = size / 2;
        if (pos <= mid) {
            temp = first;
            for(int i = 0; i < pos; i++){
                temp = temp.next;
            }
        } else {
            temp = last;
            for(int i = size - 1; i > pos; i--){
                temp = temp.prev;
            }
        }
        return temp;
    }

    /**
     * This method changes the data at index pos to item and returns the old data at index
     * pos. This method has the preconditions that pos must be between 0 (inclusive) and the
     * size of the list (exclusive) and that item cannot be equal to null.
     *
     * pre: item != null, 0 <= pos < size
     *
     * @param pos the position in the list to overwrite
     * @param item the new item that will overwrite the old item
     * @return the old item replaced
     */
    public E set(int pos, E item){
        if (item == null || pos < 0 || pos >= size) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "set. item cannot be null and pos must be between 0 inclusive" +
                    " and the size of the list exclusive.");
        }

        DoubleListNode<E> temp = getNode(pos);
        E oldData = temp.data;
        temp.data = item;
        return oldData;
    }

    /**
     * This method returns the data at index pos. This method has the precondition that pos
     * must be between 0 (inclusive) and the size of the list (exclusive).
     *
     * pre: 0 <= pos < size
     *
     * @param pos specifies which element to get
     * @return item stored in node at pos
     */
    public E get(int pos){
        if (pos < 0 || pos >= size) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "get. pos must be between 0 inclusive and the size of the list exclusive.");
        }

        DoubleListNode<E> temp = getNode(pos);
        return temp.data;
    }

    /**
     * This method removes and returns the element at index pos from the list. This method
     * has the precondition that pos must be between 0 (inclusive) and the size of the list
     * (exclusive).
     *
     * pre: 0 <= pos < size
     *
     * @param pos the position of the element to remove from the list
     * @return
     */
    public E remove(int pos){
        if (pos < 0 || pos >= size) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "remove. pos must be between 0 inclusive and the size of the list exclusive.");
        }

        DoubleListNode<E> temp = getNode(pos);
        E removedData = temp.data;
        if (size == 1){
            makeEmpty();
        } else {
            if(pos == 0){
                temp.next.prev = null;
                first = temp.next;
            } else if (pos == size - 1){
                temp.prev.next = null;
                last = temp.prev;
            } else {
                temp.prev.next = temp.next;
                temp.next.prev = temp.prev;
            }
            size--;
        }
        return removedData;
    }

    /**
     * This method removes the first instance of the data obj in the list. If obj is in the list and
     * is removed, the method returns true. If obj is not in the list, the method returns
     * false. This method has the precondition that obj cannot be equal to null.
     *
     * pre: obj != null
     *
     * @param obj The item to remove from this list.
     * @return whether obj was in the list or not
     */
    public boolean remove(E obj){
        if (obj == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "remove. obj cannot be null.");
        }

        DoubleListNode<E> temp = first;
        for(int i = 0; i < size; i++) {
            if(temp.data.equals(obj)){
                if (temp == first) removeFirst();
                else if (temp == last) removeLast();
                else {
                    temp.prev.next = temp.next;
                    temp.next.prev = temp.prev;
                    size--;
                }
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    /**
     * This method returns a sublist of the elements in the calling list from the index start
     * (inclusive) to the index stop (exclusive). The calling list should not be altered. This
     * method has the preconditions that start must be between 0 (inclusive) and the size of
     * the list (inclusive) and that stop must be between start (inclusive) and the size of the
     * list (inclusive).
     *
     * pre: start must be between 0 (inclusive) and the size of the list (inclusive) and that
     *      stop must be between start (inclusive) and the size of the list (inclusive).
     *
     * @param start index of the first element of the sublist.
     * @param stop stop - 1 is the index of the last element of the sublist.
     * @return new IList that contains the requested sub-list of the first list.
     */
    public IList<E> getSubList(int start, int stop){
        if (start < 0 || start > size || stop < start || stop > size) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "getSubList. start must be between 0 (inclusive) and the size of" +
                    " the list (inclusive). stop must be between start (inclusive) " +
                    "and the size of the list (inclusive).");
        }

        IList<E> result = new LL314<>();
        if (start < stop) {
            DoubleListNode<E> temp = getNode(start);
            for (int i = start; i < stop; i++) {
                result.add(temp.data);
                temp = temp.next;
            }
        }
        return result;
    }


    public int size(){
        return size;
    }

    /**
     * This method searches for item within the calling list and returns the index of the first
     * element equal to item. If item is not present within the list, this method returns -1.
     * This method has the precondition that item cannot be equal to null.
     *
     * pre: item != null
     *
     * @param item the element to search for in the list.
     * @return index of item in list. If not found return -1.
     */
    public int indexOf(E item){
        if (item == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "indexOf. item cannot be null.");
        }

        DoubleListNode<E> temp = first;
        for(int i = 0; i < size; i++){
            if(temp.data.equals(item)){
                return i;
            }
            temp = temp.next;
        }
        return -1;
    }

    /**
     * This method searches for item within the calling list starting at index pos and returns
     * the index of the first element starting at pos equal to item. If item is not present
     * within the list starting at index pos, this method returns -1. This method has the
     * preconditions that pos must be between 0 (inclusive) and the size of the list (exclusive)
     * and that item cannot be equal to null.
     *
     * pre: Item != null
     *
     * @param item the element to search for in the list.
     * @param pos the position in the list to start searching from
     * @return index of the first element starting at pos equal to item. If item is not present
     * within the list starting at index pos, this method returns -1.
     */
    public int indexOf(E item, int pos){
        if (item == null || pos < 0 || pos >= size) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "indexOf. item cannot be null and pos must be between 0 inclusive" +
                    " and the size of the list exclusive.");
        }

        DoubleListNode<E> temp = getNode(pos);
        for(int i = pos; i < size; i++){
            if(temp.data.equals(item)){
                return i;
            }
            temp = temp.next;
        }
        return -1;
    }

    /**
     * This method returns the list to an empty state where there are no elements in the list.
     */
    public void makeEmpty(){
        first = null;
        last = null;
        size = 0;
    }

    /**
     * Return an Iterator object for the nodes of this Linked List.
     *
     * @return an Iterator object for the nodes of this Linked List.
     */
    public Iterator<E> iterator(){
        return new LLIterator();
    }

    /**
     * This method removes a range of elements from index start (inclusive) to index stop
     * (exclusive). This method has the preconditions that start must be between 0
     * (inclusive) and the size of the list (inclusive) and that stop must be between start
     * (inclusive) and the size of the list (inclusive).
     *
     * pre: start must be between 0 (inclusive) and the size of the list (inclusive) and that
     *      stop must be between start (inclusive) and the size of the list (inclusive).
     *
     * @param start position at beginning of range of elements to be removed
     * @param stop stop - 1 is the position at the end of the range of elements
     *            to be removed
     */
    public void removeRange(int start, int stop){
        if (start < 0 || start > size || stop < start || stop > size) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "removeRange. start must be between 0 (inclusive) and the size of" +
                    " the list (inclusive). stop must be between start (inclusive) " +
                    "and the size of the list (inclusive).");
        }

        if (start == stop) return;
        if (start == 0 && stop == size) {
            makeEmpty();
        } else {
            DoubleListNode<E> startNode = (start == 0) ? null : getNode(start - 1);
            DoubleListNode<E> stopNode = (stop == size) ? null : getNode(stop);

            if (startNode == null) {
                first = stopNode;
                stopNode.prev = null;
            } else if (stopNode == null) {
                last = startNode;
                startNode.next = null;
            } else {
                startNode.next = stopNode;
                stopNode.prev = startNode;
            }
            size -= (stop - start);
        }
    }

    /**
     * This method returns a String representation of the list in the form [e0, e1, …, en].
     * The String representation includes square brackets around the list, with the elements in
     * order based on their position in the list, separated by a comma and a space.
     *
     * @return a string representation of the list
     */
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        DoubleListNode<E> temp = first;
        while (temp != null) {
            result.append(temp.data);
            if (temp.next != null) {
                result.append(", ");
            }
            temp = temp.next;
        }
        result.append("]");
        return result.toString();
    }

    /**
     * Determine if this list is equal to other. Two list are equal if they have
     * exactly the same elements depending on order.
     *
     * @param other the object to compare to this list
     * @return true if other is an instance of IList and has the same elements as
     *         this list, false otherwise
     */
    public boolean equals(Object other){
        if (this == other) {
            return true;
        }

        if (!(other instanceof IList)) {
            return false;
        }

        IList<?> otherList = (IList<?>) other;


        if (this.size() != otherList.size()) {
            return false;
        }

        Iterator<E> it = this.iterator();
        Iterator<?> otherIt = otherList.iterator();

        while (it.hasNext() && otherIt.hasNext()){
            E e1 = it.next();
            Object e2 = otherIt.next();

            if(!(e1.equals(e2))){
                return false;
            }
        }

        return true;
    }

    /**
     * Add item to the front of the list.
     * <br>pre: item != null
     * <br>post: size() = old size() + 1, get(0) = item
     *
     * @param item the data to add to the front of this list
     */
    public void addFirst(E item) {
        if (item == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "addFirst. item cannot be null.");
        }

        if (size == 0) {
            add(item);
        } else {
            DoubleListNode<E> newNode = new DoubleListNode<E>(null, item, first);
            first.prev = newNode;
            first = newNode;
            size++;
        }
    }

    /**
     * Add item to the end of the list.
     * <br>pre: item != null
     * <br>post: size() = old size() + 1, get(size() -1) = item
     *
     * @param item the data to add to the end of this list
     */
    public void addLast(E item) {
        if (item == null) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "addLast. item cannot be null.");
        }

        add(item);
    }

    /**
     * Remove and return the first element of this list.
     * <br>pre: size() > 0
     * <br>post: size() = old size() - 1
     *
     * @return the old first element of this list
     */
    public E removeFirst() {
        if (size <= 0) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "removeFirst. List cannot be empty.");
        }

        return remove(0);
    }

    /**
     * remove and return the last element of this list.
     * <br>pre: size() > 0
     * <br>post: size() = old size() - 1
     *
     * @return the old last element of this list
     */
    public E removeLast() {
        if (size <= 0) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "removeLast. List cannot be empty.");
        }

        return remove(size - 1);
    }


    /**
     * A class that represents a node to be used in a linked list.
     * These nodes are doubly linked.
     *
     * @author Mike Scott
     * @version July 25, 2005
     */

    private static class DoubleListNode<E> {

        // the data to store in this node
        private E data;

        // the link to the next node (presumably in a list)
        private DoubleListNode<E> next;

        // the reference to the previous node (presumably in a list)
        private DoubleListNode<E> prev;

        /**
         * Create a DoubleListNode that holds the specified data
         * and refers to the specified next and previous elements.
         * <br>pre: none
         * <br>post: this.data = data, this.next = next, this.prev = prev
         * <br>O(1)
         *
         * @param prev the previous node
         * @param data the  data this DoubleListNode should hold
         * @param next the next node
         */
        public DoubleListNode(DoubleListNode<E> prev, E data, DoubleListNode<E> next) {
            this.prev = prev;
            this.data = data;
            this.next = next;
        }
    }


    private class LLIterator implements Iterator<E> {
        private DoubleListNode<E> nodeWithNext;
        private boolean removeOk;

        /**
         * Sets up the iterator for the Linked List Class
         */
        public LLIterator() {
            nodeWithNext = first;
        }

        /**
         * checks if the iterator has a next element
         *
         * @return true if there is a next element, false otherwise.
         */
        public boolean hasNext() {
            return nodeWithNext != null;
        }

        /**
         * iterator moves to the next element
         *
         * @return returns the next element.
         */
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            E dataToReturn = nodeWithNext.data;
            nodeWithNext = nodeWithNext.next;
            removeOk = true;
            return dataToReturn;
        }

        /**
         * Removes the current element
         */
        public void remove() {
            if (!removeOk) {
                throw new IllegalStateException();
            }
            removeOk = false;
            DoubleListNode<E> nodeToRemove;
            if (nodeWithNext == null) {
                nodeToRemove = last;
            } else {
                nodeToRemove = nodeWithNext.prev;
            }

            if (nodeToRemove == first) {
                removeFirst();
            } else if (nodeToRemove == last) {
                removeLast();
            } else {
                nodeToRemove.prev.next = nodeToRemove.next;
                nodeToRemove.next.prev = nodeToRemove.prev;
                size--;
            }
        }
    }




}