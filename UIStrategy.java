import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**UIStrategy is a Strategy Pattern interface used for developing new styles for the board*/
public interface UIStrategy {
	/**createUndoButton() should create a JButton with the text "Undo" and format its colors
	 * @return JButton undo button*/
	public JButton createUndoButton();
	
	/**createMenuButton() should create a JButton with the text "Menu" and format its colors
	 * @return JButton menu button*/
	public JButton createMenuButton();
	
	/**createLabel() should create a JLabel with specified text and format its colors
	 * @param text String text which the JLabel should hold
	 * @return JLabel*/
	public JLabel createLabel(String text);
	
	/**createMancalaText() should create a JPanel holding a "Mancala" text for the
	 * Mancala pits and format its colors
	 * @param String playerChar should either be "A" or "B", it refers to one of the players
	 * @return JPanel panel holding the Mancala text*/
	public JPanel createMancalaText(String playerChar);
	
	/**getBackgroundColor() returns the primary color of the style's background
	 * @return Color of background*/
	public Color getBackgroundColor();
	
	/**createNavbar() creates and styles a navigation bar
	 * @return JPanel of navbar*/
	public JPanel createNavbar();
	
	/**createPitSlot() creates a JPanel used for holding a MarblePit
	 * @return JPanel*/
	public JPanel createPitSlot();
	
	/**formatPit() takes a Pit and formats its colors
	 * @param p Pit to be formatted
	 * @return Pit formatted pit*/
	public Pit formatPit(Pit p);
}
