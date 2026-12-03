package models;

import java.util.Date;
import java.util.HashMap;

/**
 *
 * @author 30504347
 */
public class Order {
    
    private int orderId;
    private Date orderDate;
    private String status;
    private double orderTotal;
    
    // HashMap<orderLineId, OrderLine>
    private HashMap<Integer, OrderLine> orderLines;
    
    // getter
    
    public int getOrderId()
    {
        return orderId;
    }
    
    public String getOrderStatus()
    {
        return status;
    }
    
    public double getOrderTotal()
    {
        return orderTotal;
    }
    
    
    public HashMap<Integer, OrderLine> getOrderLines(){
        return orderLines;
    }
    
    // setters
    
    public void setOrderId(int orderIdIn)
            
    {
        orderId = orderIdIn;
    }
    
     public void setOrderDate(Date orderDateIn)
             
    {
        orderDate = orderDateIn;
    }
     
      public void setStatus(String statusIn)
              
    {
        status = statusIn;
    }
      
       public void setOrderTotal(int orderTotalIn)
               
    {
        orderTotal = orderTotalIn;
    }
       
       public void setOrderLines(HashMap<Integer, OrderLine> orderLinesIn)
       
       {
           orderLines = orderLinesIn;
       }
       
       // constructor
       
       public Order()
       {
          orderId = 0;
          orderDate = new Date();
          status = "Ongoing";
          orderTotal = 0;
          orderLines = new HashMap<>();
       }
       
       // constructor 4 input parameters
       
       public Order(int orderIdIn, Date orderDateIn,
               String statusIn, double orderTotalIn){
           
           orderId = orderIdIn;
           orderDate = orderDateIn;
           status = statusIn;
           orderTotal = orderTotalIn;
           orderLines = new HashMap<>();
           
       }
       
       public void addOrderLine(OrderLine ol)
       {
           int orderLineId = 0;
           
           while (orderLines.containsKey(orderLineId))
           {
               orderLineId++;
           }
           
           ol.setOrderLineId(orderLineId);
           orderLines.put(orderLineId, ol);
       }
       
       public double calculateOrderTotal()
       {
           orderTotal = 0;
           
           for (OrderLine orderLine : orderLines.values())
           {
               orderTotal += orderLine.getLineTotal();
           }
           
       return orderTotal;
       }
}
