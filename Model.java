import java.util.ArrayList;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**Model is a model for holding game data in the MVC pattern*/
public class Model {
	private int playerAPoints;
	private int playerBPoints;
	private final ArrayList<ChangeListener> listeners;
	private boolean isPlayerATurn;
	private int numOfUndos;
	private int[][] pitMatrix;
	private int[][] prevPitMatrix;
	private boolean prevPlayer;
	private int prevPlayerAPoints;
	private int prevPlayerBPoints;
	private int maxCount;
	private boolean isGameOver;

	/**Model() constructs a new model and sets up its parameters*/
	public Model() {
		listeners = new ArrayList<>();
		
		pitMatrix = new int[][] {
			{0, 0, 0, 0, 0, 0},
			{0, 0, 0, 0, 0, 0}
		};
		
		prevPitMatrix = new int[][] {
			{0, 0, 0, 0, 0, 0},
			{0, 0, 0, 0, 0, 0}
		};
		
		playerAPoints = 0;
		playerBPoints = 0;
		isPlayerATurn = true;
		prevPlayer = false;
		numOfUndos = 3;
		maxCount = 0;
	}
	
	/**matrixEqual() checks if two matrices have the exact same order of elements
	 * @param m1 int[][] first matrix for comparison
	 * @param m2 int[][] second matrix for comparison
	 * @return true if they are exactly the same*/
	private boolean matrixEqual(int[][] m1, int[][] m2) {
		if (m1 == null || m2 == null) {
			return false;
		}
		
		if (m1.length != m2.length) {
			return false;
		}
		
		for (int i = 0; i < m1.length; i++) {
			if (m1[i].length != m2[i].length) {
				return false;
			}
			
			for (int j = 0; j < m1[i].length; j++) {
				if (m1[i][j] != m2[i][j]) {
					return false;
				}
			}
		}
		return true;
	}
	
	/**undo() method tries to undo the player's move.
	 * Undo will fail if there is nothing to undo or the number of undos available
	 * fall to 0.
	 * @return true if undo() is successful, false otherwise*/
	public boolean undo() {
		// Check if undo can be done
		if (matrixEqual(prevPitMatrix, pitMatrix) || numOfUndos == 0) {
			return false;
		}
		
		// Undo matrix
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 6; j++) {
				pitMatrix[i][j] = prevPitMatrix[i][j];
			}
		}
		
		numOfUndos -= 1;
		isPlayerATurn = prevPlayer;
		
		// Undo points gained by players
		playerAPoints = prevPlayerAPoints;
		playerBPoints = prevPlayerBPoints;
		
		for (ChangeListener cl : listeners) {
			cl.stateChanged(new ChangeEvent(this));
		}
		
		return true;
	}
	
	/**initPits() takes an integer and fills every pit with that integer.
	 * It resets the game and re-initializes the pits and player points.
	 * @param n int number that every pit should have.*/
	public void initPits(int n) {
		for (int i = 0; i < pitMatrix.length; i++) {
			for (int j = 0; j < pitMatrix[0].length; j++) {
				pitMatrix[i][j] = n;
			}
		}
		
		prevPitMatrix = new int[][] {
			{0, 0, 0, 0, 0, 0},
			{0, 0, 0, 0, 0, 0}
		};
		
		isGameOver = false;
		
		for (ChangeListener cl : listeners) {
			cl.stateChanged(new ChangeEvent(this));
		}
	}
	
	/**updatePrevMatrix() updates previous matrix to the current matrix*/
	private void updatePrevPitMatrix() {
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 6; j++) {
				prevPitMatrix[i][j] = pitMatrix[i][j];
			}
		}
	}
	
	/**getMaxCount() returns the total number of marbles in the game
	 * @return int max number of marbles*/
	public int getMaxCount() {
		return maxCount;
	}
	
	/**getCountAt() returns the count of marbles in the pit with specified id
	 * @param id String id of pit
	 * @return int number of marbles in the pit*/
	public int getCountAt(String id) {
		if (id.length() == 1) {
			return id.charAt(0)=='a' ? playerAPoints : playerBPoints;
		}
		return pitMatrix[(id.charAt(0)-'a')^1][id.charAt(1)-'1'];
	}
	
	/**setMaxCount() updates the max number of marbles in the game
	 * @param num int new number of total marbles in the game*/
	public void setMaxCount(int num) {
		maxCount = num;
		
		for (ChangeListener cl : listeners) {
			cl.stateChanged(new ChangeEvent(this));
		}
	}
	
	/**update() takes the id of the pit a user clicked on, and handles the action of moving
	 * the marbles from the specified pit to the rest of the board. This is the primary method
	 * for handling user action.
	 * @param id String id of the pit user clicked on*/
	public void update(String id) {
		int row = (id.charAt(0)-'a')^1;
		int col = id.charAt(1)-'1';
		
		// Current player did not click on the pit on their side
		if ((isPlayerATurn && row != 1) || (!isPlayerATurn && row != 0)) {
			return;
		}
		
		// Current player clicked on a pit with 0 marbles
		if (pitMatrix[row][col] == 0) {
			return;
		}
		
		updatePrevPitMatrix();
		prevPlayerAPoints = playerAPoints;
		prevPlayerBPoints = playerBPoints;
		
		// Reset number of undos if the next player made a move
		if (isPlayerATurn != prevPlayer) {
			prevPlayer = isPlayerATurn;
			numOfUndos = 3;
		}
		
		boolean landedInMancala = false;
		int distance = pitMatrix[row][col];
		pitMatrix[row][col] = 0;
		
		/* Keep placing 1 marble in the following pits until all marbles taken from
		 * the chosen pit are exhausted*/
		while (distance > 0) {
			for (col++; col < 6 && row == 1 && distance > 0; col++, distance--) {
				pitMatrix[row][col]++;
			}
			
			if (row != 1) {
				col--;
			}
			
			if (distance > 0 && row == 1 && isPlayerATurn) {
				playerAPoints++;
				distance--;
				landedInMancala = distance == 0;
			}
			
			if (distance > 0 && row == 1) {
				row = 0;
			}
			
			for (col--; col >= 0 && row == 0 && distance > 0; col--, distance--) {
				pitMatrix[row][col]++;
			}
			
			if (distance > 0 && row == 0 && !isPlayerATurn) {
				playerBPoints++;
				distance--;
				landedInMancala = distance == 0;
			}
			
			if (distance > 0 && row == 0) {
				row = 1;
			}
		}
		
		// If not landed on mancala, then set the turn to next player
		if (!landedInMancala) {
			col += row^1;
			
			if (pitMatrix[row][col] == 1) {
				if (isPlayerATurn && row == 1 && pitMatrix[0][col] != 0) {
					playerAPoints += 1 + pitMatrix[0][col];
					pitMatrix[1][col] = 0;
					pitMatrix[0][col] = 0;
				}
				
				if (!isPlayerATurn && row == 0 && pitMatrix[1][col] != 0) {
					playerBPoints += 1 + pitMatrix[1][col];
					pitMatrix[1][col] = 0;
					pitMatrix[0][col] = 0;
				}
			}
			
			isPlayerATurn = !isPlayerATurn;
		}
		
		// Check if 1st row is empty
		boolean isEmpty = true;
		for (int i = 0; i < 6 && isEmpty; i++) {
			if (pitMatrix[0][i] > 0) {
				isEmpty = false;
			}
		}
		
		if (isEmpty) {
			for (int i = 0; i < 6; i++) {
				playerAPoints += pitMatrix[1][i];
				pitMatrix[1][i] = 0;
			}
		}
		
		// Check if 2nd row is empty
		isEmpty = true;
		for (int i = 0; i < 6 && isEmpty; i++) {
			if (pitMatrix[1][i] > 0) {
				isEmpty = false;
			}
		}
		
		if (isEmpty) {
			for (int i = 0; i < 6; i++) {
				playerAPoints += pitMatrix[0][i];
				pitMatrix[0][i] = 0;
			}
		}
		
		isGameOver = isEmpty;
		
		for (ChangeListener cl : listeners) {
			cl.stateChanged(new ChangeEvent(this));
		}
	}
	
	/**attach() takes a ChangeListener and attaches it to the model
	 * @param cl ChangeListener to be attached*/
	public void attach(ChangeListener cl) {
		listeners.add(cl);
	}
	
	/**getPlayerAPoints() returns player A score
	 * @return int player A score*/
	public int getPlayerAPoints() {
		return playerAPoints;
	}

	/**getPlayerBPoints() returns player B score
	 * @return int player B score*/
	public int getPlayerBPoints() {
		return playerBPoints;
	}

	/**getIsPlayerATurn() returns true if it is player A's turn.
	 * @return boolean, true if player A Turn, false if player B Turn*/
	public boolean getIsPlayerATurn() {
		return isPlayerATurn;
	}
	
	/**getTurn() returns the status of the game in String format
	 * @return String status of the game*/
	public String getTurn() {
		if (isGameOver) {
			if (playerAPoints == playerBPoints) {
				return "Tie!";
			}
			return playerAPoints > playerBPoints ? "Player A Wins!" : "Player B Wins!";
		}
		return isPlayerATurn ? "Player A's Turn" : "Player B's Turn";
	}
	
	/**setPlayerAPoints() updates player A points
	 * @param i int new score for player A*/
	public void setPlayerAPoints(int i) {
		playerAPoints = i;
	}
	
	/**setPlayerBPoints() updates player B points
	 * @param i int new score for player B*/
	public void setPlayerBPoints(int i) {
		playerBPoints = i;
	}

}
