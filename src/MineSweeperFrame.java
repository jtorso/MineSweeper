import javax.swing.*;

public class MineSweeperFrame extends JFrame {
	

	public MineSweeperFrame() {
		MineSweeperPanel msp = new MineSweeperPanel();
		

		add(msp);
		
		setSize(750, 750);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
	}
}
