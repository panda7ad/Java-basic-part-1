//import java.io.*;
import java.util.Scanner;

class Employee{
    String name;
    int emp_id;
    Float sallary;

    Employee(String n ,int i,Float s){
        name=n;
        emp_id=i;
        sallary=s;
    }

    void display(){

        Float da=sallary*(10f/100);
        Float hra=sallary*(15f/100);
        float sal=sallary+da+hra;
        System.out.println("Employee name "+ name);
        System.out.println("Employee  id "+ emp_id);
        System.out.println("Employee salary "+ sal);
    }
}
public class q4Employee {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("ENETER EMPLOYEE name :- ");
        String n=sc.nextLine();
        System.out.print("ENTER EMPLOYEE ID:- ");
        int i=sc.nextInt();
        System.out.print("ENTER GROSS SALARY:- ");
        Float s=sc.nextFloat();

        Employee e= new Employee(n, i, s);

        e.display();


    }
}
