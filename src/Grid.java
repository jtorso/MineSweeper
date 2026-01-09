// VIDEO LINK: https://youtu.be/OD5fypfoKPA

import java.util.*;
public class Grid {
	public boolean[][] bombGrid; // This is the actually grid 
	public int[][] countGrid; // Is the numbers on the grid 
	private int numRows;
	private int numColumns;
	private int numBombs;
	private Random random;
	
	
	public Grid() {
		numRows = 10;
		numColumns = 10;
		bombGrid = new boolean[numRows][numColumns];
		countGrid = new int[numRows][numColumns];
		numBombs = 25;
		createBombGrid();
		createCountGrid();
	}
	
	public Grid(int rows, int cols) {
		numRows = rows;
		numColumns = cols;
		bombGrid = new boolean[numRows][numColumns];
		countGrid = new int[numRows][numColumns];
		numBombs = 25;
		createBombGrid();
		createCountGrid();
	}

	public Grid(int rows, int cols, int bombs) {
		numRows = rows;
		numColumns = cols;
		bombGrid = new boolean[numRows][numColumns];
		countGrid = new int[numRows][numColumns];
		numBombs = bombs;
		createBombGrid();
		createCountGrid();
	}

	public boolean[][] getBombGrid() {
		boolean[][] cloneBombGrid = new boolean[bombGrid.length][];
		
		for (int i = 0; i < bombGrid.length; i++) {
			cloneBombGrid[i] = bombGrid[i].clone();
		}
		
		return cloneBombGrid;
	}

	public int[][] getCountGrid() {
		int[][] cloneCountGrid = new int[countGrid.length][];
		
		for (int i = 0; i < countGrid.length; i++) {
			cloneCountGrid[i] = countGrid[i].clone();
		}
		
		return cloneCountGrid;
	}

	public int getNumRows() {
		return numRows;
	}

	public int getNumColumns() {
		return numColumns;
	}

	public int getNumBombs() {
		return numBombs;
	}
	
	public boolean isBombAtLocation(int row, int col) {// Check if bomb is here
		return bombGrid[row][col] ? true : false;
	}
	
	public int getCountAtLocation(int row, int column) {
		if (row < 0 || column < 0) {
			return 0;
		}
		return countGrid[row][column];
	}
	
	private void createBombGrid() {
		// Create 10x10 grid filled with exactly 25 bombs
		// All bombs must be have value T 
		// But want the bombs to be placed in different random areas
		random = new Random();
		
		for (int i = 0; i < numRows; i++) {
	        for (int j = 0; j < numColumns; j++) {
	            bombGrid[i][j] = false;
	        }
	    }
		
		
		int count = 0;
		int bombsPlaced = 0;
	    while (bombsPlaced < numBombs) {
	        int randomRow = random.nextInt(numRows);
	        int randomCol = random.nextInt(numColumns);
	        
	        if (!bombGrid[randomRow][randomCol]) {
	            bombGrid[randomRow][randomCol] = true;
	            bombsPlaced++;
	        }
	    }
		
		
	}

	
	private void createCountGrid() {
		for (int i = 0; i < numRows; i++) {
			for (int j = 0; j < numColumns; j++) {
				
				if (bombGrid[i][j]) {
					++countGrid[i][j]; // Spot at bomb
					// ↑ ↓ ← →
					increaseValuesAroundBomb(i, j);
				}
					
			}
		}
	}

	public void increaseValuesAroundBomb(int i, int j) {
		for (int a = i-1; a <= i+1; a++) {
			for (int b = j-1; b <= j+1; b++) {
				if (a == i && b == j) {
						continue;
				}
				if (a < 0 || a >= numRows || b < 0 || b >= numColumns ) {
						continue;
				}
				++countGrid[a][b];
			}
		}
	}
		
		

		
}
	
	
