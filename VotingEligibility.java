import java.util.Scaner;
class Eligibility{
  public static void main(String[]args){
    Scanner sc=newScanner(System.in);
    int age;
    System.out.println("Enter age");
    age=sc.nextInt();
    if(age>=18){
System.out.println("Eligible to vote");
System.out.println("Eligible for driving license");
    }
    else{
      System.out.println("Not eligible to vote");
      System.out.println("Not eligible for driving license");
    }
    if(age>=60)
System.out.println("Senior citizen");
    else
      System.out.println("Not a Senior citizen");
    sc.close();
  }
}
