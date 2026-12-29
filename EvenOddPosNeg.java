import java.util.Scanner;
class NumberCheck{
  public static void main(string[]args){
    Scannersc=newScanner(System.in);
    int n;
    System.out.print("Enter a number:");
    n=sc.nextInt();
    if(n%2==0)
      System.out.println("Even numbers");
    else
      System.out.println("odd number");
    if(n>0)
System.out.println("Posiitve number");
    else if(n<0)
System.out.println("Negative number");
    else
System.out.println("Zero");
    sc.close();
  }
}
