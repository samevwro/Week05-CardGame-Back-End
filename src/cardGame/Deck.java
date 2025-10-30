package cardGame;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Deck {
	
	private List<Card> cards = new ArrayList<Card>();
	private List<Card> tempDeck = new ArrayList<Card>();
	String[] CardNumber = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
	String[] CardSuit = {"Diamond", "Spade", "Heart", "Club"};
	
	public void populateDeck() {
		for(int j = 0; j < CardSuit.length; j++) {
		 for(int i = 0; i < CardNumber.length; i++) {
			 cards.add(new Card(CardNumber[i], CardSuit[j], (i + 2)));
		 }}}
	
	public void discribe() {
		System.out.println(cards);
	}
	
	public void deckSuffle() {
		for(Card card: cards) {
			tempDeck.add(card);
		}
		cards.clear();
		for(int i = 0; i < 52; i++) {
			Random random = new Random(); 
			int randomIndex = random.nextInt(tempDeck.size());
			cards.add(tempDeck.get(randomIndex));
			tempDeck.remove(randomIndex);
		}
		
		
	}
}
