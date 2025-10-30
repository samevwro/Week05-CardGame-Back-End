package cardGame;

public class Card {

	String number;
	String suit;
	int value;
	
	public void describe() {
		System.out.print("Number: " + number + " ");
		System.out.print("Suit: " + suit + " ");
		System.out.print("Value: " + value);
	}
	public Card(String number, String suit, int value) {
		this.number = number;
		this.suit = suit;
		this.value = value;
	}
	@Override
	public String toString() {
		return this.number + " of " + this.suit + ": Value " + this.value;
	}
	
}
