package models;

/**
 *
 * @author 30504347
 */


public class HeatPump extends Product {

    // Private attribute
    private double efficiencyRating;


    // Getter method

    public double getEfficiencyRating() {
        return efficiencyRating;
    }


    // Setter method

    public void setEfficiencyRating(double efficiencyRatingIn) {
        efficiencyRating = efficiencyRatingIn;
    }


    // Constructor - 0 input parameters

    public HeatPump() {
        super();
        efficiencyRating = 0;
    }


    // Constructor - 4 input parameters
    // Everything except productId

    public HeatPump(String productNameIn, double priceIn,
                    int stockLevelIn, double efficiencyRatingIn) {

        super(productNameIn, priceIn, stockLevelIn);

        efficiencyRating = efficiencyRatingIn;
    }


    // Constructor - 5 input parameters
    // Everything

    public HeatPump(int productIdIn, String productNameIn,
                    double priceIn, int stockLevelIn,
                    double efficiencyRatingIn) {

        super(productIdIn, productNameIn, priceIn, stockLevelIn);

        efficiencyRating = efficiencyRatingIn;
    }
}
