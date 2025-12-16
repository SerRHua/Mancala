import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import javax.swing.JComponent;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**Pit is an abstract class used for designing the MancalaPit and regular pits for holding marbles*/
@SuppressWarnings("serial")
public abstract class Pit extends JComponent implements ChangeListener {
	private final int width;
	private String id;
	private Model m;
	private Color out;
	private Color in;
	
	/**Pit() constructs a new Pit object and sets up its size*/
	public Pit(Model m, String id, int width, int height) {
		this.width = width;
		this.m = m;
		this.id = id;
		setPreferredSize(new Dimension(width, height));
	}
	
	/**getID() returns the id of the pit
	 * @return String id*/
	public String getID() {
		return id;
	}
	
	/**getWidth() returns the width of the pit
	 * @return int width*/
	public int getWidth() {
		return width;
	}
	
	/**getModel() returns the model being used by the pit
	 * @return Model*/
	public Model getModel() {
		return m;
	}
	
	/**setOuterColor() sets the outer color of the marbles
	 * @param c Color to set it to*/
	public void setOuterColor(Color c) {
		out = c;
	}
	
	/**setInnerColor() sets the inner color of the marbles
	 * @param c Color to set it to*/
	public void setInnerColor(Color c) {
		in = c;
	}
	
	/**getLimit() computes the limit of how many marbles can be in one row of the pit*/
	protected abstract double getLimit();
	
	/**getFirstY() computes the initial y coordinate for drawing marbles*/
	protected abstract double getFirstY(int count);
	
	/**getDiameter() computes the diameter of the marble*/
	protected double getDiameter() {
		return width / getLimit() * 0.7;
	}

	@Override
	public void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		
		int count = m.getCountAt(id);
		
		double limit = getLimit();
		double diameter = getDiameter();

		double x = diameter / 2;
		double y = getFirstY(count);
		
		for (int i = 0; i < count; i++) {
			if (i % limit < 1) {
				x = diameter / 2;
			}

			Ellipse2D.Double stone = new Ellipse2D.Double(x, y, diameter, diameter);
			g2.setColor(in);
			g2.fill(stone);
			g2.setColor(out);
			g2.draw(stone);
			
			x += diameter * 5 / 4;
			y = getFirstY(count) + ((i+1) / (int) limit)*(diameter*5/4);
		}
	}
	
	@Override
	public void stateChanged(ChangeEvent e) {
		repaint();
	}
}
