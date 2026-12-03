package models;


import models.Product;

/**
 *
 * @author 30504347
 */
public class SolarPanel extends Product {

    // Private attribute
    private int wattageOutput;


    // Getter method

    public int getWattageOutput() {
        return wattageOutput;
    }


    // Setter method

    public void setWattageOutput(int wattageOutputIn) {
        wattageOutput = wattageOutputIn;
    }


    // Constructor - 0 input parameters

    public SolarPanel() {
        super();

        wattageOutput = 0;
    }


    // Constructor - 4 input parameters
    // Everything except productId

    public SolarPanel(String productNameIn, double priceIn,
                      int stockLevelIn, int wattageOutputIn) {

        super(productNameIn, priceIn, stockLevelIn);

        wattageOutput = wattageOutputIn;
    }


    // Constructor - 5 input parameters
    // Everything

    public SolarPanel(int productIdIn, String productNameIn,
                      double priceIn, int stockLevelIn,
                      int wattageOutputIn) {

        super(productIdIn, productNameIn, priceIn, stockLevelIn);

        wattageOutput = wattageOutputIn;
    }
}
