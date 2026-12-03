package models;
import java.util.LinkedList;

/**
 *
 * @author 30504347
 */
public class Customer extends User{
    // Private attributes
    private String addressLine1;
    private String addressLine2;
    private String town;
    private String postcode;
    private boolean isRegistered;
    private LinkedList<Integer> cardNumbers; // stores customer card numbers
    
    // Getter methods
    public String getAddressLine1()
    {
        return addressLine1;
    }
    
    public String greeting(){
        return "Welcome, " + getFirstName() + " " + getLastName() + "!";
    }
    
    public String getAddressLine2()
    {
        return addressLine2;
    }
    
    public String getTown()
    {
        return town;
    }
    
    public String getPostcode()
    {
        return postcode;
    }
    
    public boolean getIsRegistered()
    {
        return isRegistered;
    }
    
    public LinkedList<Integer> getCardNumbers()
    {
        return cardNumbers;
    }
    
    //setters methods
    
    public void setAddressLine1(String addressLine1In)
    {
        addressLine1 = addressLine1In;
    }
    
    public void setAddressLine2(String addressLine2In)
    {
        addressLine2 = addressLine2In;
    }
    
    public void setTown(String townIn)
    {
        town = townIn;
    }
    
    public void setPostcode(String postcodeIn)
    {
        postcode = postcodeIn;
    }
    
    public void setIsRegistered (boolean isRegisteredIn)
    {
        isRegistered = isRegisteredIn;
    }
    
    // SET the customer's card number
    public void setCardNumbers (LinkedList<Integer> CardNumbers)
    {
       this.cardNumbers = cardNumbers; 
    }
    
    
    //Methods
    
    // ADD CARD
    public void addCard(int cardNo)
    {
        cardNumbers.add(cardNo);
    }
    
    // REMOVE CARD
    public void removeCard(int nodeNo)
    {
        cardNumbers.remove(nodeNo);
    }
    
    // ADD default CARD to the beggining of the list
    
    public void addFirstCard(int cardNo)
    {
       cardNumbers.addFirst(cardNo); 
    }
    
    
    
     // Constructor - 0 input parameters
 
    public Customer() {
        super();

        addressLine1 = "";
        addressLine2 = "";
        town = "";
        postcode = "";
        isRegistered = false;
        cardNumbers = new LinkedList<>();
    }


    // Constructor - 8 input parameters
    // Everything except isRegistered

    public Customer(String usernameIn, String passwordIn,
                    String firstNameIn, String lastNameIn,
                    String addressLine1In, String addressLine2In,
                    String townIn, String postcodeIn) {

        super(usernameIn, passwordIn, firstNameIn, lastNameIn);

        addressLine1 = addressLine1In;
        addressLine2 = addressLine2In;
        town = townIn;
        postcode = postcodeIn;
        isRegistered = false;
        cardNumbers = new LinkedList<>();
    }
}
