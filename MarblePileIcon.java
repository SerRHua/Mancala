import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

import javax.swing.Icon;

public class MarblePileIcon implements Icon {
	private int count;
	private int width;
	private int height;
	private int x;
	private int y;
	private String id;
	
	public MarblePileIcon(int count, int width, int height, int x, int y) {
		this.count = count;
		this.width = width;
		this.height = height;
		this.x = x;
		this.y = y;
		this.id = "";
	}
	
	public void draw(Graphics2D g2) {
		// TODO: Draw and position circles. There should be "count" many circles
		
		double initialXStoneLocation = 5;
        double initialYStoneLocation = 30;
        if(!(count==0)) {
        for(int i =0; i<count;i++) {

        Ellipse2D.Double stones = new Ellipse2D.Double(initialXStoneLocation, initialYStoneLocation,5,5);
        g2.fill(stones);
        initialXStoneLocation += 6; 
         }};

        // DUMMY CODE BELOW
        //g2.drawString("Marbles: "+count, x-width/10, y+height/2);
	}
	
	public void setID(String id) {
		this.id = id;
	}
	
	public String getID() {
		return id;
	}
	
	public int getCount() {
		return count;
	}
	
	public void setCount(int count) {
		this.count = count;
	}
	
	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		Graphics2D g2 = (Graphics2D) g;
		
		draw(g2);
	}

	@Override
	public int getIconWidth() {
		return width;
	}

	@Override
	public int getIconHeight() {
		return height;
	}

}
