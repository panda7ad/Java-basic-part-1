import java.util.Scanner;
public class EvenOdd {
    public static void main(String args[]){

        Scanner sc= new Scanner(System.in);

        System.out.print("Enter a number ");
        int num=sc.nextInt();

        findEvenOdd(num);
        int c =add(5,7);

        System.out.println(c);
    }
    public static void findEvenOdd(int num){
        if(num%2==0){
            System.out.println(num+" is EVEN");
        }
        else{
            System.out.println(num+" is ODD");
        }

    }
    public static int add(int a, int b){
        int s=a+b;
        return s;

    }
    
}
