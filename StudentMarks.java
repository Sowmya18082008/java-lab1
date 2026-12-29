import java.util.Scanner;
class StudentMarks{
  public static void main(String[]args){
    Scanner sc=newScanner(System.in);
    int m1,m2,m3,m4,m5,total;
    double percentage;
    System.out.print("Enter the marks in five subjects:");
    m1=sc.nextInt();
    m2=sc.nextInt();
    m3=sc.nextInt();
    m4=sc.nextInt();
    m5=sc.nextInt();
    total=m1+m2+m3+m4+m5;
    percentage=total/5.0;
    System.out.println("Total marks ="+ total);
System.out.println("Percentage="+percentage);
    if (percentage>=90)
System.out.println("Grade A");
    else if(percentage>=80)
System.out.println("Grade B");
    else if(percentage>=70)
System.out.println("Grade C");
    else if(percentage>=60)
System.out.println("Grade D");
    else if(percentage>=50)
System.out.println("Grade E");
    else
System.out.println("fail");
    sc.close();
  }
}
