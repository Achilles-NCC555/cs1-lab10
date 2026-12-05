/**
 * Title:  Hand class
 *
 * Description: COMPLETE THIS
 * 
 * @author your name here
 */
public class Hand 
{

	private Card[] cards;
	private int numCards;
	
	/**
	 * Name: default Hand constructor
	 * Description: allocates an array that is capable of storing at most 10 Card references
	 * sets the number of cards to 0
	 */
	public Hand()
	{
		cards = new Card[10];
		numCards = 0;
	}
	
	/** 
	 * Name: insertCard method
	 * Description: accepts a reference to the Card object to be stored in the next position in the 
	 * cards array - checks to make sure the array isn't full
	 * @param theCard a reference to the Card object to be stored in the array
	 */
	public void insertCard(Card theCard)
	{
		if (numCards < cards.length)
		{
			cards[numCards] = theCard;
			numCards++;
		}
	}
	
	/**
	 * Name: getCards method
	 * Description: makes a copy of the cards array and returns the address of the copy; 
	 * the size of the array that is returned is based upon the number of 
	 * cards currently in the hand
	 * @return a reference to the copy of the cards array 
	 */
	// PUT getCards METHOD HERE
	

	/**
	 * Name: replaceCard method
	 * Description: accepts a reference to a new Card object and the position in which 
	 * the reference should be stored; the position is expected to be in the
	 * range 0 to (number of cards -1); position is validated to ensure that 
	 * it is in this range
	 * @param pos the index where the card should be stored
	 * @param theCard the reference to the Card object to be stored in the array
	 */
	// PUT replaceCard METHOD HERE
	
	/**
	 * Name: searchCard method
	 * Description: accepts a reference to a Card to search for and determines whether 
	 * or not that card exists in the hand 
	 * @param theCard a reference to the Card to search for
	 * @return true if the card is found, false otherwise
	 */
	// PUT searchCard METHOD HERE
	
	/** 
	 * Name: findNumFaceCards method
	 * Description: counts the number of face cards (ie. value of 11, 12 or 13) in the hand and
	 * returns the count
	 * @return the number of face cards in the hand
	 */
	// PUT findNumFaceCards METHOD HERE

	
	/**
	 * Name: findLowCard method
	 * Description: finds and returns the position of the lowest card
	 * @return the index of the lowest card
	 */
	// PUT findLowCard METHOD HERE
	
	
	/**
	 * Name: replaceLowCard method
	 * Description: accepts a reference to a Card object and replaces the card 
	 * having the lowest value with the new card
	 * @param theCard a reference to the Card object that will replace the 
	 * lowest card
	 */
	// PUT replaceLowCard METHOD HERE

	
	/**
	 * Name: toString method
	 * Description: creates and returns a reference to a String with each of the card values 
	 * on a separate line
	 * @return a reference to a String containing the state of the hand
	 */
	// PUT toString METHOD HERE
	

}
