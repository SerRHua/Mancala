import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

// ViewGUI displays GUI for the Mancala game
public class ViewGUI {
	private final JLabel label;
	private String marbles;
	
	private static final int MARBLE_PILE_WIDTH = 75;
	private static final int MARBLE_PILE_HEIGHT = 70;
	private static final int WINDOW_WIDTH = 700;
	private static final int WINDOW_HEIGHT = 400;
	
	Model model;

	/**ViewGUI is the constructor holding the main code for displaying GUI*/
	public ViewGUI() {
		model = new Model();

		JFrame frame = new JFrame("Mancala");
		frame.setMaximumSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
		
		// Open Dialog to ask user what board style they want to use
		String[] styles = {"Light", "Dark"};
		int res = JOptionPane.showOptionDialog(null, 
				"Select Board Style:", 
				"Board Style Options", 
				JOptionPane.OK_OPTION, 
				JOptionPane.QUESTION_MESSAGE, 
				null, 
				styles, 
				styles[0]
		);
		
		// Switch board style to what user wants
		UIStrategy ui = new LightPanel();
		if (res == 1) {
			ui = new DarkPanel();
		}
		
		JPanel panel = new JPanel();
		panel.setLayout(new FlowLayout(FlowLayout.CENTER));
		panel.setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT-50));
		
		panel.setBackground(ui.getBackgroundColor());
		
		JPanel navbar = ui.createNavbar();
		navbar.setPreferredSize(new Dimension(WINDOW_WIDTH, 50));
		
		// Menu
		JButton menu = ui.createMenuButton();
		menu.addActionListener(e -> {
			marbles = JOptionPane.showInputDialog("Enter a valid Number");
			if (marbles == null) {
				return;
			}
			
			while (!marbles.equals("3") && !marbles.equals("4")) {
				marbles = JOptionPane.showInputDialog("Enter a 3 or 4");
				if (marbles == null) {
					return;
				}
			}
			
			int num = Integer.parseInt(marbles);
			
			
			model.setMaxCount(num*12);
			model.initPits(num);
			model.setPlayerAPoints(0);
			model.setPlayerBPoints(0);
		});
		navbar.add(menu);
		
		// Label
		label = ui.createLabel(model.getTurn());
		navbar.add(label);
		
		// Undo
		JButton undo = ui.createUndoButton();
		undo.addActionListener(e -> {
			if (!model.undo()) {
				JOptionPane.showMessageDialog(null, "Could not undo a move at this time", "Error!", JOptionPane.ERROR_MESSAGE);
			};
		});
		navbar.add(undo);
		
		panel.add(navbar);
		
		panel.add(ui.createLabel("<-- Player B"));
		
		// Create Mancalas
		Pit mancalaA = ui.formatPit(new MancalaPit(model, "a", 50, 150));
		Pit mancalaB = ui.formatPit(new MancalaPit(model, "b", 50, 150));
		model.attach(mancalaA);
		model.attach(mancalaB);

		// Create middle panel
		JPanel middle = new JPanel();
		middle.setLayout(new FlowLayout());
		middle.setPreferredSize(new Dimension(WINDOW_WIDTH, 200));
		middle.setBackground(ui.getBackgroundColor());
		
		JPanel text = ui.createMancalaText("B");
		middle.add(text);

		middle.add(mancalaB);
		
		// Panel of buttons, or marble pits
		JPanel panelButtons = new JPanel();
		panelButtons.setLayout(new GridLayout(2, 6));
		panelButtons.setBackground(ui.getBackgroundColor());

		for (int i = 1; i < 7; i++) {
			JPanel slot = ui.createPitSlot();
			slot.add(ui.createLabel("B"+(7-i)));
			
			Pit pile = ui.formatPit(new MarblePit(model, "b"+i, MARBLE_PILE_WIDTH, MARBLE_PILE_HEIGHT));
			pile.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					model.update(pile.getID());
					panelButtons.repaint();
					label.setText(model.getTurn());
					label.repaint();
				}
			});
			
			model.attach(pile);
			slot.add(pile);
			panelButtons.add(slot);
		}

		for (int i = 1; i < 7; i++) {
			JPanel slot = ui.createPitSlot();
			
			Pit pile = ui.formatPit(new MarblePit(model, "a"+i, MARBLE_PILE_WIDTH, MARBLE_PILE_HEIGHT));
			pile.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					model.update(pile.getID());
					panelButtons.repaint();
					label.setText(model.getTurn());
					label.repaint();
				}
			});
			
			model.attach(pile);
			slot.add(pile);
			slot.add(ui.createLabel(("A"+i)));
			panelButtons.add(slot);
		}

		middle.add(panelButtons);
		
		middle.add(mancalaA);

		JPanel text1 = ui.createMancalaText("A");
		middle.add(text1);

		panel.add(middle);

		JLabel playerA = ui.createLabel("Player A -->");
		panel.add(playerA);

		frame.add(panel);

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);
	}

}
