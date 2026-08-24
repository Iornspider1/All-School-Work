/*
 * BinarySearchTree.java - CS 314 Assignment 8
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name: Erik Buls
 * Email address: esb2445@my.utexas.edu
 * UTEID: esb2445
 *
 * Citations: Lecture Slides
 */

import java.util.ArrayList;
import java.util.List;

/**
 * Shell for a binary search tree class.
 * @author scottm
 * @param <E> The data type of the elements of this BinarySearchTree.
 * Must implement Comparable or inherit from a class that implements
 * Comparable.
 *
 */
public class BinarySearchTree<E extends Comparable<? super E>> {

    //Stores the root node of the tree
    private BSTNode<E> root;
    //Stores the number of nodes in the tree
    private int size;
    //Stores whether to use the left or right side when removing
    private boolean useLeft;

    /**
     *  Add the specified item to this Binary Search Tree if it is not already present.
     *  <br>
     *  pre: <tt>value</tt> != null<br>
     *  post: Add value to this tree if not already present. Return true if this tree
     *  changed as a result of this method call, false otherwise.
     *  @param value the value to add to the tree
     *  @return false if an item equivalent to value is already present
     *  in the tree, return true if value is added to the tree and size() = old size() + 1
     */
    public boolean add(E value) {
        if(value == null){
            throw new IllegalArgumentException("Violation of precondition: add." +
                    " value cannot be null.");
        }

        int oldSize = size;
        root = addHelper(value, root);
        return oldSize != size;
    }

    /**
     * Recursively goes through the binary search tree in order to verify the value
     * the client is trying to add isn't already there. Add if not found.
     *
     * post: adds value to tree and increments size.
     *
     * @param value stores the element being added
     * @param currNode stores the current node being assessed
     * @return the added node
     */
    private BSTNode<E> addHelper(E value, BSTNode<E> currNode){
        //Base Case: End of tree
        if(currNode == null) {
            size++;
            return new BSTNode<>(value);
        }

        //Recursive Cases : node != null
        int dir = value.compareTo(currNode.data);
        if(dir < 0){
            currNode.left = addHelper(value, currNode.left);
        } else if(dir > 0){
            currNode.right = addHelper(value, currNode.right);
        }
        return currNode;
    }

    /**
     *  Remove a specified item from this Binary Search Tree if it is present.
     *  <br>
     *  pre: <tt>value</tt> != null<br>
     *  post: Remove value from the tree if present, return true if this tree
     *  changed as a result of this method call, false otherwise.
     *  @param value the value to remove from the tree if present
     *  @return false if value was not present
     *  returns true if value was present and size() = old size() - 1
     */
    public boolean remove(E value) {
        if(value == null){
            throw new IllegalArgumentException("Violation of precondition: remove." +
                    " value cannot be null.");
        }

        int oldSize = size;
        useLeft = true;
        root = removeHelper(value, root);
        return oldSize != size;
    }

    /**
     * Recursively goes through the binary search tree in order to verify the value
     * the client is trying to remove is there. Remove if found.
     *
     * post: node removed and size decrements.
     *
     * @param value stores the element being removed
     * @param currNode stores the current node being assessed
     * @return the removed node
     */
    private BSTNode<E> removeHelper(E value, BSTNode<E> currNode){
        //Base Case: value doesn't exist in tree or end of tree.
        if(currNode == null){
            return null;
        }
        //Recursive Cases
        int dir = value.compareTo(currNode.data);
        //Value is to the left
        if(dir < 0){
            currNode.left = removeHelper(value, currNode.left);

        //Value is to right
        } else if(dir > 0){
            currNode.right = removeHelper(value, currNode.right);
        } else {
            //Base Case: found value
            size--;

            if(currNode.left == null && currNode.right == null){
                return null;
            } else if(currNode.left == null){
                return currNode.right;
            } else if(currNode.right == null){
                return currNode.left;
            } else {
                if (useLeft) {
                    currNode.data = maxHelper(currNode.left);
                    currNode.left = removeHelper(currNode.data, currNode.left);
                } else {
                    currNode.data = minHelper(currNode.right);
                    currNode.right = removeHelper(currNode.data, currNode.right);
                }

                useLeft = !useLeft;

                // prevent double decrement
                size++;
            }
        }
        return currNode;
    }

    /**
     *  Check to see if the specified element is in this Binary Search Tree.
     *  <br>
     *  pre: <tt>value</tt> != null<br>
     *  post: return true if value is present in tree, false otherwise
     *  @param value the value to look for in the tree
     *  @return true if value is present in this tree, false otherwise
     */
    public boolean isPresent(E value) {
        if(value == null){
            throw new IllegalArgumentException("Violation of precondition: isPresent." +
                    " value cannot be null.");
        }

        BSTNode<E> currNode = root;
        while (currNode != null){
            int dir = value.compareTo(currNode.data);
            if(dir < 0){
                currNode = currNode.left;
            } else if(dir > 0){
                currNode = currNode.right;
            } else {
                return true;
            }
        }
        return false;
    }

    /**
     *  Return how many elements are in this Binary Search Tree.
     *  <br>
     *  pre: none<br>
     *  post: return the number of items in this tree
     *  @return the number of items in this Binary Search Tree
     */
    public int size() {
        return size;
    }

    /**
     *  return the height of this Binary Search Tree.
     *  <br>
     *  pre: none<br>
     *  post: return the height of this tree.
     *  If the tree is empty return -1, otherwise return the
     *  height of the tree
     *  @return the height of this tree or -1 if the tree is empty
     */
    public int height() {
        return heightHelper(root);
    }

    /**
     * Recursively goes through the binary tree to count the
     * height of the tree.
     *
     * @param currNode stores the current node being assessed
     * @return height of the tree
     */
    private int heightHelper(BSTNode<E> currNode){
        //Base Case: at end tree
        if(currNode == null){
            return -1;
        }
        //Recursive Case: inside of tree
        return 1 + Math.max(heightHelper(currNode.left), heightHelper(currNode.right));
    }

    /**
     *  Return a list of all the elements in this Binary Search Tree.
     *  <br>
     *  pre: none<br>
     *  post: return a List object with all data from the tree in ascending order.
     *  If the tree is empty return an empty List
     *  @return a List object with all data from the tree in sorted order
     *  if the tree is empty return an empty List
     */
    public List<E> getAll(){
        List<E> result = new ArrayList<>();
        getAllHelper(root, result);
        return result;
    }

    /**
     * Recursively goes throught the binary tree to add each element to a list
     * in order.
     *
     * @param currNode stores the current node being assessed
     * @param result stores the resulting list
     */
    private void getAllHelper(BSTNode<E> currNode, List<E> result){
        //Recursive Case: inside tree
        if(currNode != null){
            getAllHelper(currNode.left, result);
            result.add(currNode.data);
            getAllHelper(currNode.right, result);
        }
        //Base Case: at end of tree
    }

    /**
     * return the maximum value in this binary search tree.
     * <br>
     * pre: <tt>size()</tt> > 0<br>
     * post: return the largest value in this Binary Search Tree
     * @return the maximum value in this tree
     */
    public E max() {
        return maxHelper(root);
    }

    /**
     * Recursively goes through each node that is greater than the previous in order
     * to find the maximum value
     *
     * @param currNode stores the current node being assessed
     * @return the maximum value stored in the tree
     */
    private E maxHelper(BSTNode<E> currNode){
        //Base Case: at greatest leaf node
        if(currNode.right == null){
            return currNode.data;
        }
        //Recursive Case: inside of tree
        return maxHelper(currNode.right);
    }

    /**
     * return the minimum value in this binary search tree.
     * <br>
     * pre: <tt>size()</tt> > 0<br>
     * post: return the smallest value in this Binary Search Tree
     * @return the minimum value in this tree
     */
    public E min() {
        return minHelper(root);
    }

    /**
     * Recursively goes through each node that is greater than the previous in order
     * to find the minimum value
     *
     * @param currNode stores the current node being assessed
     * @return the minimum value stored in the tree
     */
    private E minHelper(BSTNode<E> currNode){
        //Base Case: at smallest leaf node
        if(currNode.left == null){
            return currNode.data;
        }
        //Recursive Case: inside of tree
        return minHelper(currNode.left);
    }

    /**
     * An add method that implements the add algorithm iteratively 
     * instead of recursively.
     * <br>pre: data != null
     * <br>post: if data is not present add it to the tree, 
     * otherwise do nothing.
     * @param data the item to be added to this tree
     * @return true if data was not present before this call to add, 
     * false otherwise.
     */
    public boolean iterativeAdd(E data) {
        if(data == null){
            throw new IllegalArgumentException("Violation of precondition: iterativeAdd." +
                    " data cannot be null.");
        }

        BSTNode<E> currNode = root;
        int oldSize = size;
        while(currNode != null && oldSize == size){
            int dir = data.compareTo(currNode.data);
            if(dir < 0) {
                if(currNode.left != null){
                    currNode = currNode.left;
                } else {
                    currNode.left = new BSTNode<>(data);
                    size++;
                }

            } else if(dir > 0){
                if(currNode.right != null){
                    currNode = currNode.right;
                } else {
                    currNode.right = new BSTNode<>(data);
                    size++;
                }
            } else {
                return false;
            }
        }

        if(root == null){
            size++;
            root = new BSTNode<>(data);
        }

        return oldSize == size;
    }

    /**
     * Return the "kth" element in this Binary Search Tree. If kth = 0 the
     * smallest value (minimum) is returned.
     * If kth = 1 the second smallest value is returned, and so forth.
     * <br>pre: 0 <= kth < size()
     * @param kth indicates the rank of the element to get
     * @return the kth value in this Binary Search Tree
     */
    public E get(int kth) {
        if(kth < 0 || kth >= size()){
            throw new IllegalArgumentException("Violation of precondition: get." +
                    " kth must be between 0 and " + (size - 1) + " inclusive.");
        }

        List<E> result = new ArrayList<>();
        getHelper(kth, root, result);
        return result.get(kth);
    }

    /**
     * Recursively goes through the binary tree until the requested node is found.
     *
     * @param kth stores the node requested
     * @param currNode stores the current node being assessed
     * @param result stores the nodes' data up until the node requested
     */
    private void getHelper(int kth, BSTNode<E> currNode, List<E> result){
        //Recursive Case: inside tree
        if(currNode != null){
            getHelper(kth, currNode.left, result);
            if(result.size() <= kth){
                result.add(currNode.data);
                getHelper(kth, currNode.right, result);
            }
        }
        //Base Case: end of tree
    }

    /**
     * Return a List with all values in this Binary Search Tree 
     * that are less than the parameter <tt>value</tt>.
     * <tt>value</tt> != null<br>
     * @param value the cutoff value
     * @return a List with all values in this tree that are less than 
     * the parameter value. If there are no values in this tree less 
     * than value return an empty list. The elements of the list are 
     * in ascending order.
     */
    public List<E> getAllLessThan(E value) {
        if(value == null){
            throw new IllegalArgumentException("Violation of precondition: getAllLessThan." +
                    " value cannot be null.");
        }

        List<E> result = new ArrayList<>();
        getAllLessThanHelper(value, root, result);
        return result;
    }

    /**
     * Recursively goes through the binary tree to add all node data that is less than
     * the value inputted. Stops recursion when all nodes less than value is added.
     *
     * @param value stores the value each node data needs to be less than
     * @param currNode stores the current node being assessed
     * @param result stores resulting list
     */
    private void getAllLessThanHelper(E value, BSTNode<E> currNode, List<E> result){
        //Base Case: end of tree
        //Recursive Case: inside tree and less than value
        if(currNode != null){
            getAllLessThanHelper(value, currNode.left, result);
            if(currNode.data.compareTo(value) < 0){
                result.add(currNode.data);
                getAllLessThanHelper(value, currNode.right, result);
            }
        }
    }

    /**
     * Return a List with all values in this Binary Search Tree 
     * that are greater than the parameter <tt>value</tt>.
     * <tt>value</tt> != null<br>
     * @param value the cutoff value
     * @return a List with all values in this tree that are greater
     *  than the parameter value. If there are no values in this tree
     * greater than value return an empty list. 
     * The elements of the list are in ascending order.
     */
    public List<E> getAllGreaterThan(E value) {
        if(value == null){
            throw new IllegalArgumentException("Violation of precondition: getAllGreaterThan." +
                    " value cannot be null.");
        }

        List<E> result = new ArrayList<>();
        getAllGreaterThanHelper(value, root, result);
        return result;
    }

    /**
     * Recursively goes through the binary tree to add all node data that is greater than
     * the value inputted. Stops recursion when all nodes greater than value is added.
     *
     * @param value stores the value each node data needs to be greater than
     * @param currNode stores the current node being assessed
     * @param result stores the resulting list
     */
    private void getAllGreaterThanHelper(E value, BSTNode<E> currNode, List<E> result){
        //Base Case: end of tree
        //Recursive Case: inside tree and less than value
        if(currNode != null){
            if(currNode.data.compareTo(value) > 0){
                getAllGreaterThanHelper(value, currNode.left, result);
                result.add(currNode.data);
            }
            getAllGreaterThanHelper(value, currNode.right, result);
        }
    }

    /**
     * Find the number of nodes in this tree at the specified depth.
     * <br>pre: none
     * @param d The target depth.
     * @return The number of nodes in this tree at a depth equal to
     * the parameter d.
     */
    public int numNodesAtDepth(int d) {
        return numNodesAtDepthHelper(d, root, 0);
    }

    /**
     * Recursively goes through the binary search tree in order to count the nodes
     * at the given height.
     *
     * @param d stores the height of the number of nodes requested
     * @param currNode stores the current node being assessed
     * @param currentDepth stores the depth currently being assessed
     * @return number of nodes at the requested height
     */
    private int numNodesAtDepthHelper(int d, BSTNode<E> currNode, int currentDepth){
        //Base Case: at depth
        if(currentDepth == d){
            return 1;
        }
        //Recursive Case: above depth
        int count = 0;
        if(currNode.left != null){
            count += numNodesAtDepthHelper(d, currNode.left, currentDepth + 1);
        }
        if(currNode.right != null){
            count += numNodesAtDepthHelper(d, currNode.right, currentDepth + 1);
        }
        return count;
    }

    /**
     * Prints a vertical representation of this tree.
     * The tree has been rotated counter clockwise 90
     * degrees. The root is on the left. Each node is printed
     * out on its own row. A node's children will not necessarily
     * be at the rows directly above and below a row. They will
     * be indented three spaces from the parent. Nodes indented the
     * same amount are at the same depth.
     * <br>pre: none
     */
    public void printTree() {
        printTree(root, "");
    }

    private void printTree(BSTNode<E> n, String spaces) {
        if(n != null){
            printTree(n.getRight(), spaces + "  ");
            System.out.println(spaces + n.getData());
            printTree(n.getLeft(), spaces + "  ");
        }
    }

    private static class BSTNode<E extends Comparable<? super E>> {
        private E data;
        private BSTNode<E> left;
        private BSTNode<E> right;

        public BSTNode() {
            this(null);
        }

        public BSTNode(E initValue) {
            this(null, initValue, null);
        }

        public BSTNode(BSTNode<E> initLeft,
                       E initValue,
                       BSTNode<E> initRight) {
            data = initValue;
            left = initLeft;
            right = initRight;
        }

        public E getData() {
            return data;
        }

        public BSTNode<E> getLeft() {
            return left;
        }

        public BSTNode<E> getRight() {
            return right;
        }

        public void setData(E theNewValue) {
            data = theNewValue;
        }

        public void setLeft(BSTNode<E> theNewLeft) {
            left = theNewLeft;
        }

        public void setRight(BSTNode<E> theNewRight) {
            right = theNewRight;
        }
    }
}