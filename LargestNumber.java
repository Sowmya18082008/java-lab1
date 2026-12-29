import java.util.Scanner;
class LargestNumber{
  public static void main(String[]args){
    Scanner sc=newScanner(System.in);
    int a,b,c;
    System.out.print("Enter three numbers:");
    a=sc.nextInt();
    b=sc.nextInt();
    c=sc.nextInt();
    if(a==b&&b==c){
      System.out.println("All three numbers are equal");
    else{
      if(a>=b&&a>=c)
System.out.println("Largest="+a);
      else if(b>a&&b>=c)
System.out.println("Largest="+b);
      else
System.out.println("largest="+c);
    if(a==b||b==c||a==c)
System.out.println("Two numbers are equal");
    else
System.out.println("All numbers are different");
    }
    sc.close();
  }
}
