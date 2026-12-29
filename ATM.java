import java.util.Scanner;
class Atm{
  public static void main(String[]args){
    Scanner sc=newScanner(System.in);
    double balance,withdrawal;
    System.out.print("Enter withdrawal amount:");
    withdrawal=sc.nextDouble();
    if (withdrawal>0){
      if (withdrawal%100==0){
        if (withdrawal<=balance){
          balance=balance-withdrawal;
System.out.println("Withdrawal Successfully");
System.out.println("Remaining Balance=Rs."+balance);
        }
        else{
System.out.println("Insufficient Balance");
        }
    else{
System.out.println("withdrawal amount must be a multiple of 100");
        else{
System.out.println("Invalid withdrawal amount");
        }
        sc.close();
      }
    }
