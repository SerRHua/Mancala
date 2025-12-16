import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**DarkPanel is UI pattern that styles the board in dark mode and switches up some colors*/
public class DarkPanel implements UIStrategy {
	private static Color lightText = Color.decode("#F5F5F5");
	private static Color bgColor = Color.decode("#212121");
	private static Color pitBorderColor = Color.decode("#512DA8");
	
	@Override
	public JButton createUndoButton() {
		JButton button = new JButton("Undo");
		button.setBackground(Color.decode("#E91E63"));
		button.setForeground(lightText);
		
		return button;
	}

	@Override
	public JButton createMenuButton() {
		JButton button = new JButton("Menu");
		
		button.setBackground(Color.decode("#00BCD4"));
		button.setForeground(Color.WHITE);
		
		return button;
	}

	@Override
	public JLabel createLabel(String text) {
		JLabel label = new JLabel(text);
		
		label.setForeground(lightText);
		label.setBackground(bgColor);
		
		return label;
	}

	@Override
	public JPanel createMancalaText(String playerChar) {
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(9, 1));
		panel.add(createLabel("M"));
		panel.add(createLabel("A"));
		panel.add(createLabel("N"));
		panel.add(createLabel("C"));
		panel.add(createLabel("A"));
		panel.add(createLabel("L"));
		panel.add(createLabel("A"));
		panel.add(createLabel(""));
		panel.add(createLabel(playerChar));
		panel.setBackground(bgColor);
		return panel;
	}

	@Override
	public Color getBackgroundColor() {
		return bgColor;
	}

	@Override
	public JPanel createNavbar() {
		JPanel panel = new JPanel();
		panel.setBorder(BorderFactory.createLineBorder(lightText, 2));
		panel.setBackground(bgColor);
		return panel;
	}

	@Override
	public JPanel createPitSlot() {
		JPanel slot = new JPanel();
		slot.setLayout(new FlowLayout());
		slot.setPreferredSize(new Dimension(75, 95));
		slot.setBackground(bgColor);
		
		return slot;
	}

	@Override
	public Pit formatPit(Pit p) {
		p.setBackground(bgColor);
		p.setBorder(BorderFactory.createLineBorder(pitBorderColor, 2));
		p.setOuterColor(Color.decode("#F44336"));
		p.setInnerColor(Color.decode("#F44336"));
		return p;
	}

}
