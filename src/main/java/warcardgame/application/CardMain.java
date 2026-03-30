package warcardgame.application;

import warcardgame.controller.Console;
import warcardgame.model.Card;
import warcardgame.model.Rank;
import warcardgame.model.Suit;

public class CardMain {

	public static void main(String[] args) {
		
		createCard(Rank.ACE,Suit.HEARTS);
		createCard(Rank.KING,Suit.DIAMONDS);
		createCard(Rank.QUEEN	,Suit.CLUBS);
		createCard(Rank.TEN,Suit.SPADES);

	}

	private static void createCard( Rank rank, Suit suit) {
		Card aceOfHearts = new Card(rank,suit);
		Console.message(aceOfHearts +" well created !");
		Console.message("with "+ aceOfHearts.rank() + " as rank and " + aceOfHearts.suit() + " as suit.");
		Console.message("The display of this card is : "+ aceOfHearts.toText());
		Console.message(Console.SEPARATOR_LINE);
	}

	
	/*private static void transformEachSuitElementIntoRightCode() {
		Console.message("--------------------");
		Console.message("Transform each suit element into right code");
		Console.message("--------------------");
		Console.message("The display of " + Suit.CLUBS + " is "+ Suit.CLUBS.code());
		Console.message("The display of " + Suit.DIAMONDS + " is "+ Suit.DIAMONDS.code());
		Console.message("The display of " + Suit.HEARTS + " is "+ Suit.HEARTS.code());
		Console.message("The display of " + Suit.SPADES + " is "+ Suit.SPADES.code());
	}*/
}