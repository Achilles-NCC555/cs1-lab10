/**
 * Title: Card class
 *
 * Description: Description: This class will represent a single playing card 
 * that has a value between 1 and 13 and a suit (clubs, diamonds, hearts or 
 * spades).  A card can return its value, suit, point value or reference to a 
 * String containing the card's value and suit.  It can check to see if two 
 * cards have the same value or the same suit or if a card is a face card.
 * 
 * @author CSC 120 Instructor
 */
public class Card
{
    // instance variables
    private int value;
    private String suit;

    /**
     * Name: parameterized Card constructor 
     * Description: gets called when an object of the Card class is instantiated 
     * sending a number as an argument -- it determines the value and suit of the 
     * card based upon the number received
     * @param num a number that gets converted to a value between 1 and 13
     * and a suit
     */
    public Card(int num)
    {
        int suitNumber;
        value = num % 13;
        if (value == 0)
            value = 13;
        suitNumber = num / 13;
        if (suitNumber == 0)
            suit = new String("clubs");
        else if (suitNumber == 1)
            suit = new String("diamonds");
        else if (suitNumber == 2)
            suit = new String("hearts");
        else if (suitNumber == 3)
            suit = new String("spades");
        else
            suit = new String("ERROR");
    }

    /**
     * Name: getValue method
     * Description: returns what's stored in the instance variable value
     * @return the state of the instance variable value
     */
    public int getValue()
    {
        return value;
    }

    /**
     * Name: getSuit method
     * Description: returns what's stored in the instance variable suit
     * @return a reference to a String that contains the state of the instance 
     * variable suit
     */
    public String getSuit()
    {
        return suit;
    }

    /** 
     * Name: equalValue method
     * Description: determines if the otherCard's value is the same as this card's value
     * @param otherCard a reference to the Card object (assumes the object has been 
     * instantiated) to compare to this Card object
     * @return true if the values are equal, false if the values are not equal
     */
    public boolean equalValue(Card otherCard)
    {
        if (this.value == otherCard.value)
            return true;
        else
            return false;
    }

    /**
     * Name: equalSuit method
     * Description: determines if the otherCards's suit is the same as this card's suit
     * @param otherCard a reference to the Card object (assumes the object has been 
     * instantiated) to compare to this Card object
     * @return true if the suits are the same, false if they are not
     */
    public boolean equalSuit(Card otherCard)
    {
        if (this.suit.equals(otherCard.suit))
            return true;
        else
            return false;
    }

    /**
     * Name: getPointValue method
     * Description: this method returns the point value for the card - 10 for a face card, 
     * the actual value for cards 1 through 10
     * @return the point value of the card
     */
    public int getPointValue()
    {
        if (value > 10)
            return 10;
        else
            return value;
    }
    
    /**
     * Name: equalCard method
     * Description: determines if the otherCard has the same value and suit as this card
	 * @param otherCard a reference to a Card object (assumes the object has been 
     * instantiated) to compare to this Card object
     * @return true if the value and suits are the same, false if they are not
     */
    public boolean equalCard(Card otherCard)
    {
    	if (this.equalValue(otherCard) && this.equalSuit(otherCard))
    		return true;
    	else
    		return false;
    }
    
    /**
     * Name: isAFaceCard method
     * Description: determines if this card is a face card
     * @return true if this card is a face card, false if it is not
     */
    public boolean isAFaceCard()
    {
    	if (value > 10)
    		return true;
    	else
    		return false;
    }

    /**
     * Name: toString method
     * Description: this method returns the state of the card object
     * @return a reference to a String object that contains the values stored
     * in the instance variables
     */
    public String toString()
    {
        if (value == 1)
            return (new String("Ace of " + suit));
        else if (value == 11)
            return (new String("Jack of " + suit));
        else if (value == 12)
            return (new String("Queen of " + suit));
        else if (value == 13)
            return (new String("King of " + suit));
        else
            return (new String(value + " of " + suit));
    }
}
