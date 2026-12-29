import java.util.Scanner;
class Consumption{
  public static void main(String[]args){
    Scanner sc=newScanner(System.in);
    int electricity;
    int water;
    System.out.print("Enter electricity consumption:");
    electricity=sc.nextInt();
    System.out.print("Enter water consumption:");
    water=sc.nextInt();
    if(electricity<100&&water<5000)
      System.out.println("Low consumption");
    else if (electricity<100&&electricity<=300)||(water>=5000&&water<=10000))
System.out.printf("Moderate Consumption");
    else
       System.out.println("High Consumption");
    sc.close()
      }
}
