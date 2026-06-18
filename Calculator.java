import java.util.Scanner;
public class Calculator{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int choice;
do{
    System.out.println("\n===== SIMPLE CALCULATOR =====");
    System.out.print("Enter first number : ");
    double num1=sc.nextDouble();
    System.out.print("Enter second number : ");
    double num2=sc.nextDouble();
    System.out.print("Enter operator (+,-,*,/,%) : ");
    char op=sc.next().charAt(0);
    double result=0;
    boolean valid=true;
    switch(op){
    case '+':
    result=num1+num2;
    break;
    case '-':
    result=num1-num2;
    break;
    case '*':
    result=num1*num2;
    break;
    case '/':
    if(num2==0){
    System.out.println("Division by zero is not possible");
    valid=false;
    }
    else{
    result=num1/num2;
    }
    break;
    case '%':
    result=num1%num2;
    break;
    default:
    System.out.println("Invalid operator");
    valid=false;
    }
    if(valid){
    System.out.println("Result = "+result);
    }
    System.out.print("Enter 1 to continue or 0 to exit : ");
    choice=sc.nextInt();
    }while(choice==1);
    System.out.println("Exiting Calculator...");
sc.close();
}
}