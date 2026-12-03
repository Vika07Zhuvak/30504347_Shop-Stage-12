package models;

/**
 *
 * @author 30504347
 */
public class Product {
    
    // Private attributes
    private int productId;
    private String productName;
    private double price;
    private int stockLevel;
    
    //Getter methods/operation
    
    public int getProductId(){
        return productId;
    }
    
    public String getProductName(){
        return productName;
    }
    
    public double getPrice(){
        return price;
    }
    
    public int getStockLevel(){
        return stockLevel;
    }
    
    
    
    // Setter methods
    
    public void setProductId(int productIdIn){
        //Attribute = inputParameter
        productId = productIdIn;
    }
    
    public void setProductName(String productNameIn){
        //Attribute = inputParameter
        productName = productNameIn;
    }
    
    public void setPrice(double priceIn){
        //Attribute = inputParameter
        price = priceIn;
    }
    
    public void setStockLevel(int stockLevelIn){
        //Attribute = inputParameter
        stockLevel = stockLevelIn;
    }
    
    
    // Constructor - 0 input parameters
    
    public Product(){
        productId = 0;
        productName = "";
        price = 0;
        stockLevel = 0;
        
    }
    
    // Constructor - 3 input parameters
    //All attributes expect ProductId
    
    public Product(String productNameIn, double priceIn, int stockLevelIn){
        productId = 0;
        productName = productNameIn;
        price = priceIn;
        stockLevel = stockLevelIn;
    }
    
    // Costructor - 4 input parameters
    // All attributes
    
    public Product(int productIdIn, String productNameIn,
            double priceIn, int stockLevelIn){
        
        productId = productIdIn;
        productName = productNameIn;
        price = priceIn;
        stockLevel = stockLevelIn;
    }
    
    @Override
    public String toString()
    {
        return productName + " - £" + String.format("%.2f", price);
    }
    
    
    
}
