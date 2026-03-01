import java.util.Scanner;

class Student{
    String name; //if private
    int age;     //if private

    void insertMethod(String n,int a){
        name=n;
        age=a;
    }

    void displayInfo(){
        System.out.println(name+" "+age);
    }
}
public class by_method {
    public static void main(String args[]){

        try (Scanner sc = new Scanner(System.in)) {
            Student s1=new Student();

            System.out.print("Enter name :-");
            s1.name=sc.nextLine(); //then instead of s1.name it will be string n
            System.out.print("Enetr Age :-");
            s1.age=sc.nextInt();  // and int a

            s1.insertMethod(s1.name,s1.age); // n // a
            s1.displayInfo();
        }
    }
    
}
