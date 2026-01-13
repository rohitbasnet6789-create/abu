package week10hw;

public class Order{
    private int orderId;
    private String customerName;
    private double amount;
    
    public Order(int orderId, String customerName, double amount){
    
        this.orderId=orderId;
        this.customerName=customerName;
        this.amount=amount;
    }
    
    public void setOrderId(int newId)
    {
        this.orderId=newId;
    }
    
    public int getOrderId()
    {
        return this.orderId;
    }
    
    public void setCustomerName(String customerName)
    {
        this.customerName=customerName;
    }
    
    public String getCustomerName()
    {
        return this.customerName;
    }
    
    public void setAmount(double amount)
    {
        this.amount=amount;
    }
    
    public double getAmount()
    {
        return this.amount;
    }
    
    public double calculateFinalAmount()
    {
        return this.amount;
    }
    
    public double calculateFinalAmount(double discountAmount)
    {
        return calculateFinalAmount() - discountAmount;
    }
    
    @Override
    public String toString()
    {
        return "Order details =  Order Id:"+getOrderId()+",Order name:"+getCustomerName()+",Order amount:"+getAmount()+"";
    }
}
