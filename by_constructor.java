public class by_constructor {
    String name;
    int age;

    by_constructor(String n,int a){
        name=n;
        age=a;
    }

    void display(){
        System.out.println(age+" "+name);
    }
    public static void main(String args[]){
        by_constructor b1= new by_constructor("MOON", 21);

        b1.display();

    }

    
}
