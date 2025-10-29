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
	public String getNumber() {
		return this.number;
	}
	public String getSuit() {
		return this.suit;
	}
	public int getValue() {
		return this.value;
	}
	
}
