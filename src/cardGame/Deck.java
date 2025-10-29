package cardGame;

import java.util.ArrayList;
import java.util.List;

public class Deck {
	List<Card> cards = new ArrayList<Card>();
	String[] CardNumber = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
	String[] CardSuit = {"Diamond", "Spade", "Heart", "Club"};
	
	
	public static void populateDeck() {
		for(int j = 0; j < CardSuit.length; j++) {		
		 for(int i = 0; i < CardNumber.length; i++) {
			 int value = 1;
			 cards.add(new Card(CardNumber[i], CardSuit[j], value));
			 value++;
		 }}}
	
	public void discribe() {
		System.out.println(cards);
	}
}
