/*
 * MathMatrix.java - CS 314 Assignment 2
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name: Erik Buls
 * Email address: esb2445@my.utexas.edu
 * UTEID: esb2445
 *
 * Citation: Sneha
 */

import java.util.Arrays;

/**
 * A class that models a mathematical matrix.
 */
public class MathMatrix {

    // TODO: INCLUDE INSTANCE VARIABLES HERE AND DELETE COMMENT
    //Instance variables
    private int[][] values;

    /**
     * Create a MathMatrix with cells equal to the values in mat. A "deep"
     * copy of mat is made. Changes to mat after this constructor do not affect
     * this Matrix and changes to this MathMatrix do not affect mat
     *
     * @param mat mat !=null, mat.length > 0, mat[0].length > 0,
     *            mat is a rectangular matrix
     */
    public MathMatrix(int[][] mat) {
        if (mat.length < 1 || mat[0].length < 1 || !rectangularMatrix(mat)) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "MathMatrix. both parameters must be greater than 0. " +
                    "numRows: " + mat.length +
                    ", numCols: " + mat[0].length);
        }

        //Create a deep copy of mat
        int[][] newValues = new int[mat.length][mat[0].length];
        for(int i = 0; i < newValues.length; i++){
            newValues[i] = Arrays.copyOf(mat[i], mat[i].length);
        }

        values = newValues;
    }

    /**
     * Create a MathMatrix of the specified size with all cells set to the
     * intialValue.
     *
     * pre: numRows > 0, numCols > 0
     *
     * post: create a matrix with numRows rows and numCols columns. All
     * elements of this matrix equal initialVal. In other words after this
     * method has been called getVal(r,c) = initialVal for all valid r and c.
     *
     * @param numRows    numRows > 0
     * @param numCols    numCols > 0
     * @param initialVal all cells of this Matrix are set to initialVal
     */
    public MathMatrix(int numRows, int numCols, int initialVal) {
        if (numRows < 1 || numCols < 1) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "MathMatrix. both parameters must be greater than 0. " +
                    "numRows: " + numRows +
                    ", numCols: " + numCols);
        }

        //create new array filled with initialVal
        int[][] newValues = new int[numRows][numCols];
        for(int i = 0; i < newValues.length; i++){
                Arrays.fill(newValues[i], initialVal);
        }

        values = newValues;
    }

    /**
     * Get the number of rows.
     *
     * @return the number of rows in this MathMatrix
     */
    public int getNumRows() {
        return values.length;
    }

    /**
     * Get the number of columns.
     *
     * @return the number of columns in this MathMatrix
     */
    public int getNumColumns() {
        return values[0].length;
    }

    /**
     * Get the value of a cell in this MathMatrix.
     *
     * pre: row 0 <= row < getNumRows(), col 0 <= col < getNumColumns()
     *
     * @param row 0 <= row < getNumRows()
     * @param col 0 <= col < getNumColumns()
     * @return the value at the specified position
     */
    public int getVal(int row, int col) {
        if (row < 0 || row > getNumRows() || col < 0 || col > getNumColumns()) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "getVal. both parameters must be in bounds of matrix. " +
                    "row: " + row +
                    ", col: " + col);
        }

        return values[row][col];
    }

    /**
     * Implements MathMatrix addition, (this MathMatrix) + rightHandSide.
     *
     * pre: rightHandSide != null, rightHandSide.getNumRows() = getNumRows(),
     * rightHandSide.getNumColumns() = getNumColumns()
     *
     * post: This method does not alter the calling object or rightHandSide
     *
     * @param rightHandSide rightHandSide.getNumRows() = getNumRows(),
     *                      rightHandSide.getNumColumns() = getNumColumns()
     * @return a new MathMatrix that is the result of adding this Matrix to
     * rightHandSide. The number of rows in the returned Matrix is equal to the
     * number of rows in this MathMatrix. The number of columns in the returned
     * Matrix is equal to the number of columns in this MathMatrix.
     */
    public MathMatrix add(MathMatrix rightHandSide) {
        if (rightHandSide == null || rightHandSide.getNumRows() != getNumRows()
                || rightHandSide.getNumColumns() != getNumColumns()) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "add. Parameter must have the same length of rows and cols " +
                    "as other Matrix. MathMatrix: " + rightHandSide);
        }

        int[][] sumVals = new int[getNumRows()][getNumColumns()];

        for(int row = 0; row < getNumRows(); row++){
            for(int col = 0; col < getNumColumns(); col++){
                sumVals[row][col] = getVal(row, col) + rightHandSide.getVal(row, col);
            }
        }

        return new MathMatrix(sumVals);
    }

    /**
     * Implements MathMatrix subtraction, (this MathMatrix) - rightHandSide.
     *
     * pre: rightHandSide != null, rightHandSide.getNumRows() = getNumRows(),
     * rightHandSide.getNumColumns() = getNumColumns()
     *
     * post: This method does not alter the calling object or rightHandSide
     *
     * @param rightHandSide rightHandSide.getNumRows() = getNumRows(),
     *                      rightHandSide.getNumColumns() = getNumColumns()
     * @return a new MathMatrix that is the result of subtracting rightHandSide
     * from this MathMatrix. The number of rows in the returned MathMatrix is
     * equal to the number of rows in this MathMatrix.The number of columns in
     * the returned MathMatrix is equal to the number of columns in this
     * MathMatrix.
     */
    public MathMatrix subtract(MathMatrix rightHandSide) {
        if (rightHandSide == null || rightHandSide.getNumRows() != getNumRows()
                || rightHandSide.getNumColumns() != getNumColumns()) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "subtract. Parameter must have the same length of rows and cols " +
                    "as calling Matrix. rightHandSide: " + rightHandSide);
        }

        int[][] sumVals = new int[getNumRows()][getNumColumns()];

        for(int row = 0; row < getNumRows(); row++){
            for(int col = 0; col < getNumColumns(); col++){
                sumVals[row][col] = getVal(row, col) - rightHandSide.getVal(row, col);
            }
        }

        return new MathMatrix(sumVals);
    }

    /**
     * Implements matrix multiplication, (this MathMatrix) * rightHandSide.
     *
     * pre: rightHandSide != null, rightHandSide.getNumRows() = getNumColumns()
     *
     * post: This method should not alter the calling object or rightHandSide
     *
     * @param rightHandSide rightHandSide.getNumRows() = getNumColumns()
     * @return a new MathMatrix that is the result of multiplying this
     * MathMatrix and rightHandSide. The number of rows in the returned
     * MathMatrix is equal to the number of rows in this MathMatrix. The number
     * of columns in the returned MathMatrix is equal to the number of columns
     * in rightHandSide.
     */
    public MathMatrix multiply(MathMatrix rightHandSide) {
        if (rightHandSide == null || rightHandSide.getNumRows() != getNumColumns()) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "multiply. Parameter must have the numRows = numColumns "+
                    "of calling Matrix. rightHandSide: " + rightHandSide);
        }

        int[][] productVals = new int[getNumRows()][rightHandSide.getNumColumns()];

        for(int row = 0; row < getNumRows(); row++){
            for(int col = 0; col < rightHandSide.getNumColumns(); col++){
                for(int k = 0; k < getNumColumns(); k++){
                    productVals[row][col] += getVal(row, k) * rightHandSide.getVal(k, col);
                }
            }
        }

        return new MathMatrix(productVals);
    }

    /**
     * Create and return a new Matrix that is a copy of this matrix, but with
     * all values multiplied by a scale value.
     *
     * pre: none
     *
     * post: returns a new Matrix with all elements in this matrix multiplied
     * by factor. In other words after this method has been called
     * returned_matrix.getVal(r,c) = original_matrix.getVal(r, c) * factor
     * for all valid r and c.
     *
     * @param factor the value to multiply every cell in this Matrix by.
     * @return a MathMatrix that is a copy of this MathMatrix, but with all
     * values in the result multiplied by factor.
     */
    public MathMatrix getScaledMatrix(int factor) {
        int[][] scaledVals = new int[getNumRows()][getNumColumns()];

        for (int row = 0; row < getNumRows(); row++) {
            for (int col = 0; col < getNumColumns(); col++){
                scaledVals[row][col] = getVal(row, col) * factor;
            }
        }

        return new MathMatrix(scaledVals);
    }

    /**
     * Get a transpose of this MathMatrix, this Matrix is not changed.
     *
     * pre: none
     *
     * @return a transpose of this MathMatrix
     */
    public MathMatrix getTranspose() {
        int[][] transposedVals = new int[getNumColumns()][getNumRows()];

        for(int col = 0; col < getNumColumns(); col++){
            for(int row = 0; row < getNumRows(); row++){
                transposedVals[col][row] = getVal(row, col);
            }
        }

        return new MathMatrix(transposedVals);
    }

    /**
     * Override equals.
     *
     * @return true if rightHandSide is the same size as this MathMatrix and all
     * values in the two MathMatrix objects are the same, false otherwise
     */
    public boolean equals(Object rightHandSide) {
        /*
         * CS 314 Students: The following is standard equals method code.
         * We will learn about in the coming weeks.
         *
         * We use getClass instead of instanceof because we only want a
         * MathMatrix to equal another MathMatrix as opposed to any possible
         * sub classes. We would use instance of if we were implementing am
         * interface and wanted to equal other objects that are instances of
         * that interface but not necessarily MathMatrix objects.
         */

        if (rightHandSide == null || this.getClass() != rightHandSide.getClass()) {
            return false;
        }
        // Now, we know rightHandSide refers to a non-null MathMatrix object,
        // so safe to cast.
        MathMatrix otherMathMatrix = (MathMatrix) rightHandSide;
        // Now, we can access the private instance variables of otherMathMatrix
        // and/or call MathMatrix methods on otherMathMatrix.

        if(otherMathMatrix.getNumRows() != getNumRows() || otherMathMatrix.getNumColumns() != getNumColumns()){
            return false;
        }
        for(int row = 0; row < getNumRows(); row++){
            for(int col = 0; col < getNumColumns(); col++){
                if(otherMathMatrix.getVal(row, col) != getVal(row, col)){
                    return false;
                }
            }
        }

         return true;
    }

    /**
     * Override toString.
     *
     * @return a String with all elements of this MathMatrix. Each row is on a
     * separate line. Spacing based on longest element in this Matrix.
     */
    public String toString() {
        int longestNum = 0;
        for(int row = 0; row < getNumRows(); row++){
            for(int col = 0; col < getNumColumns(); col++){
                int valLength = (" " + getVal(row, col)).length();
                if(valLength > longestNum){
                    longestNum = valLength;
                }
            }
        }

        StringBuilder toString = new StringBuilder();
        for(int row = 0; row < getNumRows(); row++){
            toString.append("|");
            for(int col = 0; col < getNumColumns(); col++){
                toString.append(String.format("%" + longestNum + "d", getVal(row, col)));
            }
            toString.append("|\n");
        }



        return toString.toString();
    }

    /**
     * Return true if this MathMatrix is upper triangular. To be upper
     * triangular all elements below the main diagonal must be 0.
     *
     * pre: this is a square matrix. getNumRows() == getNumColumns()
     *
     * @return true if this MathMatrix is upper triangular, false otherwise.
     */
    public boolean isUpperTriangular() {
        if (getNumRows() != getNumColumns()) {
            throw new IllegalArgumentException("Violation of precondition: " +
                    "isUpperTriangular. numRows must equal numColumns. " +
                    "numRows: " + getNumRows() +
                    ", numColumns: " + getNumColumns());
        }

        for(int row = 0; row < getNumRows(); row++){
            for(int col = 0; col < row; col++){
                if(getVal(row, col) != 0){
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Ensure mat is a rectangular matrix. Method is public so client classes
     * can also use it.
     *
     * @param mat mat != null, mat must have at least one row,
     *            there must be at least one column in the first row, and
     *            all rows in mat must have the same number of columns.
     * @return true if mat is rectangular, false otherwise.
     */
    public static boolean rectangularMatrix(int[][] mat) {
        if (mat == null || mat.length == 0) {
            throw new IllegalArgumentException("argument mat may not be null and must "
                    + " have at least one row. mat = " + Arrays.toString(mat));
        } else if (mat[0] == null) {
            throw new IllegalArgumentException("argument may not have null rows. "
                    + "mat = " + Arrays.toString(mat));
        } else if (mat[0].length == 0) {
            throw new IllegalArgumentException("argument mat must have at least "
                    + "one column per row.");
        }
        boolean isRectangular = true;
        int row = 1;
        final int COLUMNS = mat[0].length;
        while (isRectangular && row < mat.length) {
            // Odd to put this here. Maybe do a two pass approach?
            if (mat[row] == null) {
                throw new IllegalArgumentException("argument may not have null rows. "
                        + "mat = " + Arrays.toString(mat));
            }
            isRectangular = (mat[row].length == COLUMNS);
            row++;
        }
        return isRectangular;
    }

}