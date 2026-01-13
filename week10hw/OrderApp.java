package week10hw;

public class OrderApp
{
    public static void main(String[] args)
    {
        NormalOrder N1=new NormalOrder(10,"Abipsa",80000);
        System.out.println("normal order");
        System.out.println(N1);
        System.out.println("Final Amount:"+N1.calculateFinalAmount());
        System.out.println("last(500):"+N1.calculateFinalAmount(500));
        
        PremiumOrder P1=new PremiumOrder(18,"Rohit",100000);
        System.out.println("premium order");
        System.out.println(P1);
        System.out.println("Final Amount:"+P1.calculateFinalAmount());
        System.out.println("Final(1000):"+P1.calculateFinalAmount(1000));
    }
}
