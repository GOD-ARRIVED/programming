import java.util.Scanner;
public class bookPrice{
    
    public final int unitPrice = 100;
    public final int  discountPercent = 10;
    
    private String Customer ;
    private int quantity;
    private boolean discount ;


public bookPrice (String Customer,int quantity , boolean discount)
{
    this.Customer = Customer;
    this.quantity = quantity ;
    this.discount= discount;
}
public bookPrice(String customer, int quantity)
    {
        this(customer, quantity, false);
    }
public int getBasePrice()
{
    return quantity*unitPrice;
}
 public double getDiscountAmount()
    {
        if (discount)
        {
            return getBasePrice() *  discountPercent  / 100.0;
        }
        return 0.0;
    }
      public double getAmountPayable()
    {
        return getBasePrice() - getDiscountAmount();
    }
     public void printReceipt()
    {
        System.out.println("Customer: " + Customer);
        System.out.println("Quantity: " + quantity + "   Discount: "
                           + (discount ? "Yes" : "No"));
        System.out.println(money("Base charge: Rs ", getBasePrice()));
        System.out.println(money("Discount: Rs ", getDiscountAmount()));
        System.out.println(money("Amount payable: Rs ", getAmountPayable()));
    }

    private String money(String label, double amount)
    {
        return label + String.format("%.2f", amount);
    }
}


