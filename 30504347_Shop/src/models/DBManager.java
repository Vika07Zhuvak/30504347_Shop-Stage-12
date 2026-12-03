package models;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.SQLException;




/**
 *
 * @author 30504347
 */
public class DBManager {
    
    // attributes
    
    private final String driver = "net.ucanaccess.jdbc.UcanaccessDriver";
    private final String connectionString = 
            "jdbc:ucanaccess://Data\\ShopDB.accdb";
    
    
    
    
     //NEW LOG IN METHOD Customer
    
    public Customer customerLogin(String username, String password)
    
    {
        ArrayList<Customer> allCustomers = loadCustomers();
        
        for(Customer customer : allCustomers)
            
            // check each customer for matching login details 
        
        {
            if(customer.getUsername().equals(username) && 
                    customer.getPassword().equals(password))
            {
                return customer;
            }
        }
        return null;
    }
    
    //NEW LOG IN METHOD Staff
    
    public Staff staffLogin(String username, String password)
    
    {
        ArrayList<Staff> allStaff = loadStaff();
        
        for(Staff staff : allStaff)
        
            // check each staff member for matching login details
        {
            if(staff.getUsername().equals(username) && 
                    staff.getPassword().equals(password))
            {
                return staff;
            }
        }
        return null;
    }
    
    
    
    
    // load customer
    
    public ArrayList<Customer> loadCustomers()
    {
         ArrayList<Customer> allCustomers = new ArrayList();
         
         
         try
         {
            Class.forName(driver);
            
            Connection conn = DriverManager.getConnection(connectionString);
            
            Statement stmt = conn.createStatement();
            
            // Retrieves customer records from the database.
            ResultSet rs = stmt.executeQuery("SELECT * FROM Customers");
         
         // reads each customer record
         while(rs.next())
         {
           String username = rs.getString("Username");  
           String password = rs.getString("Password");
           String firstName = rs.getString("FirstName");
           String lastName = rs.getString("LastName");
           String addressLine1 = rs.getString("AddressLine1");
           String addressLine2 = rs.getString("AddressLine2");
           String town = rs.getString("Town");
           String postCode = rs.getString("PostCode");
           
           
           
           // crete customer object using data from database 
           Customer customerFromDB = new Customer(username, password, firstName,
           lastName, addressLine1, addressLine2, town, postCode );
           
           
           // add staff to arrayList
           allCustomers.add(customerFromDB);
         }
         
         }
         catch(Exception ex)
         {
               System.out.println("Error loadingCustomer: " + ex.getMessage());
         }
         
         finally
         {
             return allCustomers;
         }
    }
    
    // load staff
    
    public ArrayList<Staff> loadStaff()
    {
         ArrayList<Staff> allStaff = new ArrayList();
         
         
         try
         {
            Class.forName(driver);
            
            Connection conn = DriverManager.getConnection(connectionString);
            
            Statement stmt = conn.createStatement();
            
            // Retrieves staff records from the database.
            ResultSet rs = stmt.executeQuery("SELECT * FROM Staff");
         
         // reads each staff record
         while(rs.next())
         {
           String username = rs.getString("Username");  
           String password = rs.getString("Password");
           String firstName = rs.getString("FirstName");
           String lastName = rs.getString("LastName");
           String position = rs.getString("Position");
           double salary = rs.getDouble("Salary");
           
           
           // crete staff object using data from database 
           Staff staffFromDB = new Staff(username, password, firstName,
           lastName, position, salary );
           
           
           // add staff to arrayList
           allStaff.add(staffFromDB);
         }
         
         }
         catch(Exception ex)
         {
               System.out.println("Error loadingStaff: " + ex.getMessage());
         }
         
         finally
         {
             return allStaff;
         }
    }
    
    // load products 
    public ArrayList<Product> loadProducts()
    {
         ArrayList<Product> allProducts = new ArrayList();
         
         
         try
         {
            Class.forName(driver);
            
            Connection conn = DriverManager.getConnection(connectionString);
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Products");
         
         
         while(rs.next())
         {
           int productId = rs.getInt("ProductId");  
           String productName = rs.getString("ProductName");
           double price = rs.getDouble("Price");
           int stockLevel = rs.getInt("StockLevel");
           String productType = rs.getString("ProductType");
           
           
           // Creates the correct product object based on its type.
           if (productType != null &&
                   productType.equalsIgnoreCase("Solar Panel"))
           {
               int wattageOutput =
                       rs.getInt("WattageOutput");
               
               SolarPanel solarPanelFromDB = 
                       new SolarPanel(productId, productName, price, stockLevel, wattageOutput);
               
               allProducts.add(solarPanelFromDB);
               
               
           }
           
           else if (productType != null &&
                   productType.equalsIgnoreCase("Heat Pump"))
           {
               double efficiencyRating = 
                       rs.getDouble("EfficiencyRating");
               
               HeatPump heatPumpFromDB = 
                       new HeatPump(productId, productName, price, 
                       stockLevel, efficiencyRating);
               
               allProducts.add(heatPumpFromDB);
           }
           
           else if (productType != null &&
                   productType.equalsIgnoreCase("Spare Part"))
           {
               String partFor = rs.getString ("PartFor");
               String technicalDescription = rs.getString("TechnicalDescription");
               int energyRating = rs.getInt("EnergyRating");
               
               SparePart sparePartFromDB = 
                       new SparePart (productId, productName, price, stockLevel, 
                       partFor, technicalDescription, energyRating);
               
               allProducts.add(sparePartFromDB);
           }
           
           
          }
         
         
         // Closes the database resources.
         rs.close();
         stmt.close();
         conn.close();
         
         } catch (Exception ex){
             System.out.println("Error loading Products: " + ex.getMessage());
         }
         return allProducts;   
 }
    
    
    // Saves a completed order to the database.
    public boolean saveOrder(Order order, String username)
    {
        
        // Creates an SQL INSERT statement for the order.
        String sql = "INSERT INTO Orders " 
                +"(OrderDate, Username, OrderTotal , Status)"
                +"VALUES(?, ?, ?, ?)";
        
        try(Connection conn = DriverManager.getConnection(connectionString);
                PreparedStatement ps = conn.prepareStatement(sql)) {
            
            
            // Sets the order date, username, total and status.
            ps.setTimestamp(1, new java.sql.Timestamp(System.currentTimeMillis()));
            ps.setString(2, username);
            ps.setDouble(3, order.calculateOrderTotal());
            ps.setString(4, "Completed");
            
            
            ps.executeUpdate();
            
            return true;
        }
        
        catch(SQLException e){
            e.printStackTrace();
            return false;
        }
        
        
    }
    
    
    // Deletes a product from the database using its ID.
    public boolean deleteProduct(int productId)
    {
        String sql = "DELETE FROM Products WHERE ProductId = ?";
        
        try(Connection conn = DriverManager.getConnection(connectionString);
                PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setInt(1, productId);
            int rowsDeleted = ps.executeUpdate();
            return rowsDeleted>0;
        }
        
        catch (SQLException e)
        {
            e.printStackTrace();
            return false;
        }
    }
    
    
    // updates an existingproduct in the database
    public void editProduct(Product p)
    
    {
      try
      {
          Class.forName(driver);
          
          Connection conn = DriverManager.getConnection(connectionString);
          
          String sql;
          
          if (p instanceof SolarPanel)
        {
          sql = "UPDATE Products SET ProductName = ?, "
            + "Price = ?, StockLevel = ?, WattageOutput = ? "
            + "WHERE ProductId = ?";
        }
         else if (p instanceof HeatPump)
             
        {
          sql = "UPDATE Products SET ProductName = ?, "
            + "Price = ?, StockLevel = ?, EfficiencyRating = ? "
            + "WHERE ProductId = ?";
        }
         else if (p instanceof SparePart)
        {
          sql = "UPDATE Products SET ProductName = ?, "
            + "Price = ?, StockLevel = ?, PartFor = ?, "
            + "TechnicalDescription = ?, EnergyRating = ? "
            + "WHERE ProductId = ?";
        }
        else
        {
         return;
        }
              
          // prepares the SQL statement to update the selected product.
          PreparedStatement stmt = conn.prepareStatement(sql);
          
          
          // sets the updated product name price and stock level
          stmt.setString(1, p.getProductName());
          stmt.setDouble(2, p.getPrice());
          stmt.setInt(3, p.getStockLevel());
          
          
          
          // sets the specific attribute value for solar panel and heat pump
          if (p instanceof SolarPanel)
          {
            stmt.setInt(4,((SolarPanel) p).getWattageOutput());
           
          }
          else if (p instanceof HeatPump)
          {
            
            stmt.setDouble(4,((HeatPump) p).getEfficiencyRating());
          }
          
          else if (p instanceof SparePart)
          {
              SparePart part = (SparePart) p;
              
              stmt.setString(4, part.getPartFor());
              stmt.setString(5, part.getTechnicalDescription());
              stmt.setInt(6, part.getEnergyRating());
              
              
           }
          
          
       
          // identifies the product to update using its unique ID
          if (p instanceof SparePart)
          
          {
             stmt.setInt(7, p.getProductId());
          }
          else
          {
              stmt.setInt(5, p.getProductId());
          }
          
          
          
          // EXECUTES the sql update to save changes in the database.
          stmt.executeUpdate();
          
          // Closes the statement and database connection.
          stmt.close();
          conn.close();
      }  
      
      catch(Exception ex)
      {
          System.out.println("Error editing product: " + ex.getMessage());
      }
    }
}
