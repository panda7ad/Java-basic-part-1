import java.util.*;
public class collatz{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number:-");
        long n=sc.nextInt();

        while(n>1){
            if(n%2==0){
                n=n/2;
            }
        else{
            n=n*3+1;
        }
        System.out.println(n);
        }
    }
}
