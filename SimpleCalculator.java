import java.util.Scanner;
class Calculator{
  public static void main(String[]args){
    Scanner sc=newScanner(System.in);
    double a,b,result;
    char op;
    System.out.print("Enter two numbers");
    a=sc.nextDouble();
    b=sc.nextDouble();
    System.out.print("Enter operator:");
    op=sc.next().charAt(0);
    Switch(op){
      case'+':
           result=a+b;
System.out.println("Result="+result);
           break;
      case'-':
           result=a-b;
           break;
      case'*':
           result=a*b;
System.out.println("Result="+result);
           break;
      case'/':
           i(b!=0)
System.out.println("Result="+(a/b));
      else
System.out.println("Division by zero not possible");
      break;
      default:
System.out.println("Invalid operator");
    }
    sc.close();
  }
}
