package sudokuSolver;

import java.util.Arrays;

public class SudokuModel implements SudokuSolver {
	private int[][] sudoku = new int[9][9];
	private static int[] FIRST = {0, 1, 2};
	private static int[] SECOND = {3, 4, 5};
	private static int[] THIRD = {6, 7, 8};
	
	@Override
	public boolean solve() {
		return solve(0, 0);
	}
	
	private boolean solve(int row, int col) {
		if (row == 9) {
			return true;
		}
		if (col == 9) {
			return solve(row + 1, 0);
		}
		
		if (sudoku[row][col] == 0) {
			for (int digit = 1; digit <= 9; digit++) {
				if (isValid(row, col, digit)) {
					sudoku[row][col] = digit;
					if (solve(row, col + 1)) {
						return true;
					}
				}
			}
			sudoku[row][col] = 0;
			return false;
		}
		
		if (isValid(row, col, sudoku[row][col])) {
			return solve(row, col+1);
		}
		return false;
	}


	@Override
	public void add(int row, int col, int digit) {
		try {
			if (digit < 1 || digit > 9) {
				throw new IllegalArgumentException("Digit has to be in range [1..9]");
			}
			sudoku[row-1][col-1] = digit;
		} catch (Exception e) {
			throw new IllegalArgumentException("Row and col has to be in range [1..9]");
		}

	}

	@Override
	public void remove(int row, int col) {
		try {
			sudoku[row-1][col-1] = 0;
		} catch (Exception e) {
			throw new IllegalArgumentException("Row and col has to be in range [1..9]");
		}

	}

	@Override
	public int get(int row, int col) {
		try {
			return sudoku[row-1][col-1];
		} catch (Exception e) {
			throw new IllegalArgumentException("Row and col has to be in range [1..9]");
		}
	}

	@Override
	public boolean isValid() {
		for (int r = 0; r < 9; r++) {
			for (int c = 0; c < 9; c++) {
				if (!isValid(r, c, sudoku[r][c])) {
					return false;
				}
			}
		}
		return true;
	}
	
	private boolean isValid(int row, int col, int digit) {
		if (digit == 0) {
			return true;
		}
		
		if (checkRow(row, col, digit)) {
			if (checkCol(row, col, digit)) {
				if (checkBox(row, col, digit)) {
					return true;
				}
			}
		}
		
		return false;
	}
	
	private boolean checkRow(int row, int col, int digit) {
		for (int c = 0; c < col; c++) {
			if (digit == sudoku[row][c]) {
				return false;
			}
		}
		for (int c = col + 1; c < 9; c++) {
			if (digit == sudoku[row][c]) {
				return false;
			}
		}
		return true;
	}
	
	private boolean checkCol(int row, int col, int digit) {
		for (int r = 0; r < row; r++) {
			if (digit == sudoku[r][col]) {
				return false;
			}
		}
		for (int r = row + 1; r < 9; r++) {
			if (digit == sudoku[r][col]) {
				return false;
			}
		}
		return true;
	}
	
	private boolean checkBox(int row, int col, int digit) {
		int[] rows;
		int[] cols;
		
		if (row < 3) {
			rows = Arrays.copyOf(FIRST, 3);
		} else if (row < 6) {
			rows = Arrays.copyOf(SECOND, 3);
		} else {
			rows = Arrays.copyOf(THIRD, 3);
		}
		
		if (col < 3) {
			cols = Arrays.copyOf(FIRST, 3);
		} else if (col < 6) {
			cols = Arrays.copyOf(SECOND, 3);
		} else {
			cols = Arrays.copyOf(THIRD, 3);
		}
		
		for (int r : rows) {
			for (int c : cols) {
				if (r != row || c != col) {
					if (sudoku[r][c] == digit) {
						return false;
					}
				}
			}
		}
		return true;
	}
	
	@Override
	public void clear() {
		sudoku = new int[9][9];

	}

	@Override
	public void setMatrix(int[][] m) {
		if (m.length != 9) {
			throw new IllegalArgumentException("Wrong dimension of matrix");
		}
		for (int[] xs : m) {
			if (xs.length != 9) {
				throw new IllegalArgumentException("Wrong dimension of matrix");
			}
			for (int x : xs) {
				if (x < 0 || x > 9) {
					throw new IllegalArgumentException("Input must be in range [1..9]");
				}
			}
		}
		sudoku = Arrays.copyOf(m, 9);
	}

	@Override
	public int[][] getMatrix() {
		return Arrays.copyOf(sudoku, 9);
	}

}
