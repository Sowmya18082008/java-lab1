import java.util.Scanner;
class ShoppingDiscount{
  public static void main(String[]args){
    Scanner sc=newScanner(System.in);
    double amount,discount=0;
    double DiscountAmount,FinalAmount;
    System.out.print("Enter purchase amount");
    amount=sc.nextDouble();
    if(amount<1000)
      discount=0;
    else if(amount<5000)
      discount=5;
    else if(amount<10000)
      discount=10;
    else
      discount=15;
    DiscountAmount=amount*discount/100;
    FinalAmount=amount-discount+amount;
    System.out.println("Original Amount=Rs."+amount);
    System.out.println("Discount=Rs."+discount+"%");
    System.out.println("Final Payable Amount=Rs."+FinalAmount);
    sc.close();
  }
}
