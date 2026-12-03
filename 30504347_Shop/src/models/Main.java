package models;

import models.DBManager;
import models.Customer;
import java.util.ArrayList;
/**
 *
 * @author 30504347
 */
public class Main {
    
    public static void main(String[] args)
    {
        DBManager db = new DBManager();
        
        
        // check log in for customer 
        
        String testUsername = "DonaldL";
        String testPassword = "blehbleh";
        
        Customer customer = db.customerLogin(testUsername, testPassword);
        
    if(customer != null)
     {
      System.out.println("Success: "+ customer.getFirstName() + " "
              + customer.getLastName() + " logged in" );
     }
    
    else
     {
        System.out.println("Invalid login");
     }
    
    // check log in for  staff
    
    String testStaffUsername = "JamesH1";
    String testStaffPassword = "blahblah1";
        
    Staff staff = db.staffLogin(testStaffUsername, testStaffPassword);
        
    if(staff != null)
     {
      System.out.println("Success: "+ staff.getFirstName() + " "
              + staff.getLastName() + " logged in" );
     }
    
    else
     {
        System.out.println("Invalid staff login");
     }
        
   }
        
  }

