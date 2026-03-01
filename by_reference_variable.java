class student{
    String name;
    int age;

    void display(){
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
    }
}
public class by_reference_variable{
    public static void main(String args[]){
        student s1=new student();
        s1.name="Rahul";
        s1.age=27;

        s1.display();

    }

}
