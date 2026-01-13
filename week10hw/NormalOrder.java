package week10hw;

public class NormalOrder extends Order{
    public NormalOrder(int orderId, String customerName, double amount){
        super(orderId, customerName, amount);
    }
    
    @Override
    public double calculateFinalAmount(){
        double tax=getAmount()*0.05;
        return super.calculateFinalAmount()+tax;
    }
}
