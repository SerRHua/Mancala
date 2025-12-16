/**MancalaPit is a Pit holding the marbles a player has collected*/
@SuppressWarnings("serial")
public class MancalaPit extends Pit {	
	
	/**MancalaPit() constructs a new MancalaPit object*/
	public MancalaPit(Model m, String id, int width, int height) {
		super(m, id, width, height);
	}
	
	@Override
	protected double getLimit() {
		return Math.ceil(Math.sqrt(getModel().getMaxCount())/Math.sqrt(3));
	}
	
	@Override
	protected double getFirstY(int count) {
		double limit = getLimit();
		return (super.getModel().getMaxCount()/limit+1 - count/limit) * getDiameter()/2;
	}
}
