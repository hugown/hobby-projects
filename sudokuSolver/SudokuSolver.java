package sudokuSolver;

public interface SudokuSolver {
	/**
	 * Solves the sudoku.
	 * 
	 * @return True if the a solution exists, else false.
	 */
	boolean solve();

	/**
	 * Puts digit in the box (row, col).
	 * 
	 * @param row   The row
	 * @param col   The column
	 * @param digit The digit to insert
	 * @throws IllegalArgumentException if row, col or digit is outside of range
	 *                                  [1..9]
	 */
	void add(int row, int col, int digit);

	/**
	 * Removes the digit in the box (row, col).
	 * 
	 * @param row The row
	 * @param col The column
	 * @throws IllegalArgumentException if row or col is outside of range [1..9]
	 */
	void remove(int row, int col);

	/**
	 * Returns the digit in box (row, col)
	 * 
	 * @param row The row
	 * @param col The column
	 * @return The digit in (row, col)
	 * @throws IllegalArgumentException if row or col is outside of range [1..9]
	 */
	int get(int row, int col);

	/**
	 * Checks that all filled in digits follows the the sudoku rules.
	 * 
	 * @return True if all digits follow the rules, else False
	 */
	boolean isValid();

	/**
	 * Clears all digits from the matrix.
	 */
	void clear();

	/**
	 * Fills the grid with the digits in m. The digit 0 represents an empty box.
	 * 
	 * @param m the matrix with the digits to insert
	 * @throws IllegalArgumentException if m has the wrong dimension or contains
	 *                                  values outside the range [0..9]
	 */
	void setMatrix(int[][] m);

	/**
	 * Returns the sudoku matrix.
	 * 
	 * @return The matrix
	 */
	int[][] getMatrix();
}
