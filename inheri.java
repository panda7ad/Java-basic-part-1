class calc{
    public int add(int a,int b){
        return a+b;
    }
    public int sub(int a,int b){
        return a-b;
    }

    public void show(){
        System.out.println("in calc");
    }
}
class AdvCalc extends calc{
    public int multi(int a,int b){
        return a*b;
    }
    public int div(int a,int b){
        return a/b;
    }
    public void show1(){
        System.out.println("in advcalc");
    }

}


public class inheri {
    public static void main(String abc[]){
        
        AdvCalc r1=new AdvCalc();

        int n1=r1.add(20,20);
        int n2=r1.sub(47,27);
        int n3=r1.multi(344,899);
        int n4=r1.div(40,20);

        r1.show();
        r1.show1();




        System.out.println(n1+" "+n2+" "+n3+" "+n4);
    }
}
