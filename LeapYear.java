import java.util.Scanner;
class LeapYear{
  public static void main(String[]args){
    Scanner sc=newScanner(System.in);
    int year;
    System.out.print("Enter a year:");
    year=sc.nextInt();
    if (year%400==0||(year%4==0&&year%100!=0))
      System.out.println("Leap Year");
    else
      System.out.println("Not a Leap Year");
    sc.close();
  }
}
