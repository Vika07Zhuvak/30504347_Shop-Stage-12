package models;


import models.Product;



/**
 *
 * @author 30504347
 */
public class SparePart extends Product{
    
    // attributes
    private String partFor;
    private String technicalDescription;
    private int energyRating;
    
    // getters 
    
    public String getPartFor()
            
    {
        return partFor;
    }
    
    public String getTechnicalDescription()
            
    {
        return technicalDescription;
    }
    
    public int getEnergyRating()
            
    {
        return energyRating;
    }
    
    // setters
    
    public void SetPartFor(String partForIn)
            
    {
       partFor = partForIn; 
    }
    
    public void SetTechnicalDescription(String technicalDescriptionIn)
            
    {
       technicalDescription = technicalDescriptionIn; 
    }
    
    public void SetEnergyRating(int energyRatingIn)
            
    {
       energyRating = energyRatingIn; 
    }
    
    // constructors
    // 0 parameters
    
    public SparePart()
    {
        super();
        
        partFor = "";
        technicalDescription = "";
        energyRating = 0;
        
    }
    
    // 5 parameters
    public SparePart(String productNameIn, double priceIn, int stockLevelIn, 
            String partForIn, String technicalDescriptionIn)
    {
        super(productNameIn, priceIn, stockLevelIn);
        
        partFor = partForIn;
        technicalDescription = technicalDescriptionIn;
        energyRating = 0;
    }
    
    // 6 parameters includes productId
    
    public SparePart(int productIdIn, String productNameIn, double priceIn, int stockLevelIn, 
            String partForIn, String technicalDescriptionIn, int energyRatingIn)
            
    {
        super(productIdIn, productNameIn, priceIn, stockLevelIn);
        
        partFor = "";
        technicalDescription = technicalDescriptionIn;
        energyRating = energyRatingIn;
    }
    
   }
