package cardGame;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Game {
	
	Map<Integer, List<Card>> players = new HashMap<>();
	
	public Map<Integer, List<Card>> gameStart(int playerCount) {
				
		Deck deckGame = new Deck();
		deckGame.populateDeck();
		deckGame.deckSuffle();
		
		for(int i = 1; i <= playerCount; i++) {
			players.put(i, deckGame.getHand(5));
		}
		return players;
		}
}
