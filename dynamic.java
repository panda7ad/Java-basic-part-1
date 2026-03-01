class A{
    public void show(){
        System.out.println("In A ");
    }
}
class B extends A{
    public void show(){
        System.out.println("In B");
    }
}
class C extends B{
    public void show(){
        System.out.println("in c");
    }
}


public class dynamic {
    public static void main(String a[]){
        A obj = new B();
        obj.show();

        obj=new A();
        obj.show();

        obj=new C();
        obj.show();
    }
    
}
