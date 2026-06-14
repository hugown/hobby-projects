package sudokuSolver;

import java.awt.*;

import javax.swing.*;

public class SudokuWindow {
	private JTextField[][] boxes;
	private SudokuSolver solver;
	
	public SudokuWindow() {
		solver = new SudokuModel();
		boxes = new JTextField[9][9];
		for (int r = 0; r < 9; r++) {
			for (int c = 0; c < 9; c++) {
				boxes[r][c] = new JTextField(2);
			}
		}
		for (int r = 0; r < 9; r++) {
			for (int c = 0; c < 9; c++) {
				if (r < 3 || r > 5) {
					if (c < 3 || c > 5) {
						boxes[r][c].setBackground(new Color(200, 220, 240));
					}
				}
				if (r > 2 && r < 6) {
					if (c > 2 && c < 6) {
						boxes[r][c].setBackground(new Color(200, 220, 240));
					}
				}
			}
		}
		
		SwingUtilities.invokeLater(() -> createWindow());
	}
	
	private void createWindow() {
		JFrame frame = new JFrame("Sudoku");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container pane = frame.getContentPane();
		
		JPanel grid = new JPanel(new GridLayout(9,9));
		grid.setBackground(new Color(235, 235, 235));
		for (JTextField[] xs : boxes) {
			for (JTextField x : xs) {
				grid.add(x);
			}
		}
		
		JPanel buttons = new JPanel(new FlowLayout());
		buttons.setBackground(new Color(200, 200, 200));
		JButton solve = new JButton("Solve");
		JButton clear = new JButton("Clear");
		buttons.add(solve);
		buttons.add(clear);
		
		solve.addActionListener(event -> {
			try {
				int[][] nbrs = new int[9][9];
				boolean valid = true;
				try {
					for (int r = 0; r < 9; r++) {
						for (int c = 0; c < 9; c++) {
								if (boxes[r][c].getText().equals("")) {
									nbrs[r][c] = 0;
								} else if ((boxes[r][c].getText().equals("0"))){
									throw new IllegalArgumentException("Input must be in range [1..9]");
								} else {
									nbrs[r][c] = Integer.parseInt(boxes[r][c].getText());
								}
						}
					}
				} catch (NumberFormatException e) {
					JOptionPane.showMessageDialog(null, "Input must be a non-decimal number");
					valid = false;
				}
				solver.setMatrix(nbrs);
				if (solver.solve() && valid) {
					int[][] solved = solver.getMatrix();
					for (int r = 0; r < 9; r++) {
						for (int c = 0; c < 9; c++) {
							boxes[r][c].setText(String.valueOf(solved[r][c]));
						}
					}
				} else if (valid) {
					JOptionPane.showMessageDialog(null, "Unsolvable sudoku");
				}
			} catch (IllegalArgumentException e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
		});
		
		clear.addActionListener(event -> {
			for (JTextField[] xs : boxes) {
				for (JTextField x : xs) {
					x.setText("");
				}
			}
		});
		
		pane.add(grid, BorderLayout.NORTH);
		pane.add(buttons, BorderLayout.SOUTH);
		
		frame.pack();
		frame.setVisible(true);
	}
}
