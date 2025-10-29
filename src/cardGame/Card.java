package cardGame;

public class Card {

	int number;
	String suit;
	int value;
	
	public void describe() {
		System.out.print(number);
		System.out.print(suit);
		System.out.print(value);
	}
	public Card(int number, String suit, int value) {
		this.number = number;
		this.suit = suit;
		this.value = value;
	}
	public int getNumber() {
		return this.number;
	}
	public String getSuit() {
		return this.suit;
	}
	public int getValue() {
		return this.value;
	}
	
}
