/**MarblePit is a Pit holding the marbles of a pit. It is one of the pits in the middle*/
@SuppressWarnings("serial")
public class MarblePit extends Pit {
	
	/**MarblePit() constructs a new MarblePit object*/
	public MarblePit(Model m, String id, int width, int height) {
		super(m, id, width, height);
	}
	
	@Override
	protected double getLimit() {
		return Math.ceil(Math.sqrt(super.getModel().getMaxCount()));
	}

	@Override
	protected double getFirstY(int count) {
		double limit = getLimit();
		return (limit + 1 - (count/limit)) * (getDiameter()/2);
	}
}