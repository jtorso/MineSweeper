import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MineSweeperPanel extends JPanel implements ActionListener {

	public int i, j, k;
	private Grid grid;
	private JButton[][] btns;
	private int countRevealed;
	private int inputRow, inputCol, inputBomb;
	
	public MineSweeperPanel() {
		
		userInput();

		resetBoard(inputRow, inputCol, inputBomb);
		
		
	}//end of MineSweeperPanel
	
	// Play again
	public void clearBoard() {

		userInput();

		resetBoard(inputRow, inputCol, inputBomb);
	}
	
	// Private helper to get rows, columns, bombs
	private void userInput() {
		int rows = 0;
		int cols = 0;
		int bombs = 0;
		try {
			rows = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter how many rows you want in the game?"));
			cols = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter how many columns you want in the game?"));
			bombs = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter how many bombs you want in the game?"));
			
		} catch (Exception e) {
			rows = 5;
			cols = 5;
			bombs = 5;
			// \n10 rows\n10 columns\n25 Bombs
			JOptionPane.showMessageDialog(null, "You entered invalid number so you will"
					+ " play with default \n"+rows+" rows \n"+cols+" columns \n"+bombs+" Bombs");
			
		}
		inputRow = rows;
		inputCol = cols;
		inputBomb = bombs;
	}
	
	// Helper to reset board
	private void resetBoard(int row, int col, int bombs) {
		this.removeAll();
		grid = new Grid(row, col, bombs);


		setLayout(new GridLayout(row, col));
		btns = new JButton[row][col];
		
		countRevealed = row * col;

		printMethods();
		
		createPanel();
		
	    
		revalidate();         
	    repaint(); 
	}
	
	// end of helper methods
	
	public void createPanel() {
		for (int row = 0; row < grid.getNumRows(); row++) {
		    for (int col = 0; col < grid.getNumColumns(); col++) {

		        JButton btn = new JButton();
		        btn.addActionListener(this);

		        btn.putClientProperty("isBomb", grid.isBombAtLocation(row, col));
		        btn.putClientProperty("count", grid.getCountAtLocation(row, col));
		        btn.putClientProperty("revealed", false);
		        
		        btn.setOpaque(true);  
		        btn.setBorderPainted(true);
		        
		        btns[row][col] = btn;  
		        add(btn, BorderLayout.CENTER);
		    }
		}
	}// end of createPanel
	
	

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		JButton btnClicked = (JButton) e.getSource();
		
		for (int row = 0; row < grid.getNumRows(); row++) {
	        for (int col = 0; col < grid.getNumColumns(); col++) {
	            if (btns[row][col] == btnClicked) {
	            	

	                int count = (int) btns[row][col].getClientProperty("count");
	                boolean isBomb = (boolean) btns[row][col].getClientProperty("isBomb");
	                btns[row][col].putClientProperty("revealed", true);
	                btnClicked.setEnabled(false);
	                
               	 	--countRevealed;
	                showColor(row, col, count);
	                if (isBomb) {
	                	loseGameOver();
	                } else if (countRevealed <= grid.getNumBombs()) {
	                	youWin();
	                } else if (count == 0) {
		                btnClicked.setText(String.valueOf(count));
		                revealValuesAround(row, col);
	                } else {
		                btnClicked.setText(String.valueOf(count));
	                }
	            }
	        }
	    }
		
	}// end of actionPerformed
	
	// Reveal color for specific btn
	public void showColor(int row, int col, int count) {
		
		if (count == 0) {
			btns[row][col].setBackground(new Color(124, 252, 0));
		} else if (count <= 3) {
			btns[row][col].setBackground(new Color(255, 221, 146));
		} else if (count <= 8) {
			btns[row][col].setBackground(new Color(255, 165, 0));
		}
	} // end of show color
	
	// Reveal all colors
	public void showColorAll() {
		
		for (int row = 0; row < grid.getNumRows(); row++) {
	        for (int col = 0; col < grid.getNumColumns(); col++) {

                int count = (int) btns[row][col].getClientProperty("count");

                boolean isBomb = (boolean) btns[row][col].getClientProperty("isBomb");
                if (isBomb) {
                	btns[row][col].setBackground(new Color(255, 0, 10));
                } else {
                	showColor(row, col, count);
                }
	        }
		}
	} // end of show all color
	
	private void disableAllButtons() {
	    for (int row = 0; row < grid.getNumRows(); row++) {
	        for (int col = 0; col < grid.getNumColumns(); col++) {
	            btns[row][col].setEnabled(false);
	        }
	    }
	} // end of disable
	
	// Reveal values around 0
	public void revealValuesAround(int i, int j) {
		for (int a = i-1; a <= i+1; a++) {
			for (int b = j-1; b <= j+1; b++) {
				if (a == i && b == j) {
					continue;
				}
				if (a < 0 || a >= grid.getNumRows() || b < 0 || b >= grid.getNumColumns() ) {
					continue;
				}
				--countRevealed;
				btns[a][b].putClientProperty("revealed", true);
                int count = (int) btns[a][b].getClientProperty("count");
                btns[a][b].setEnabled(false);
                
                btns[a][b].setText(String.valueOf(count));
                showColor(a, b, count);
				
			}
		}
	} // end of reveal
	
	// YOU WIN
	public void youWin() {
		showFullBoard();
		disableAllButtons();
		int yesNo = JOptionPane.showConfirmDialog(null,  "You Win\nPlay Again???", "Try again?", JOptionPane.YES_NO_OPTION);
		
		if(yesNo == JOptionPane.YES_OPTION) {
			clearBoard();
		} else {
			System.exit(0);
		}
	} // end of win
	
	// YOU LOSE
	public void loseGameOver() {
		showFullBoard();
		disableAllButtons();
		int yesNo = JOptionPane.showConfirmDialog(null,  "You Lose\nPlay Again???", "Try again?", JOptionPane.YES_NO_OPTION);
		
		if(yesNo == JOptionPane.YES_OPTION) {
			clearBoard();
		} else {
			System.exit(0);
		}
	} // end of lose
	
	// Reveal Board
	public void showFullBoard() {
		ImageIcon bomb = new ImageIcon("imgs/bomb.png");

		showColorAll();
		bomb = new ImageIcon(bomb.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
		
		for (i = 0; i < grid.getNumRows(); i++) {
	        for (j= 0; j < grid.getNumColumns(); j++) {

                int count = (int) btns[i][j].getClientProperty("count");
                boolean isBomb = (boolean) btns[i][j].getClientProperty("isBomb");
                if (isBomb) {
                	btns[i][j].setIcon(bomb);               
                } else {
                    btns[i][j].setText(String.valueOf(count));
                }
                
                
	        }
		}
	}// end of show board
	


	public void printMethods() {
		for (i = 0; i < grid.getNumRows(); i++) {
			for (j = 0; j < grid.getNumColumns(); j++) {
				System.out.print(grid.bombGrid[i][j] + " ");
			}
			System.out.println();
		}
		
		for (i = 0; i < grid.getNumRows(); i++) {
			for (j = 0; j < grid.getNumColumns(); j++) {
				System.out.print(grid.countGrid[i][j] + " ");
			}
			System.out.println();
		}
	}//end of printMethods
	
	

} // end of class
