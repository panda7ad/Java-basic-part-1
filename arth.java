import java.io.*;
public class arth {
    public static void main(String args[]){
        try{
            BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
            System.out.println("Enter the 2-no's");
            int i=Integer.parseInt(br.readLine());
            int j=Integer.parseInt(br.readLine());
            System.out.println("add is " + (i+j));
            System.out.println("sub is " +(i-j));
            System.out.println("modulo is " +(i%j));
        }catch(Exception e){}

    }
}
