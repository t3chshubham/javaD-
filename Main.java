import java.util.Scanner;
public class Main{
     public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
         float p, t, r, i;
         System.out.println("Enter the principal: ");
         p=sc.nextFloat();

         System.out.println("Enter the time in year: ");
         t=sc.nextFloat();

         System.out.println("Enter rate of interest: ");
         r=sc.nextFloat();
         
         Bank b=new Bank();   //object create then store in variable
         i=b.simpleInt(p, t, r);   //method calling
         System.out.println("Simple Interest= "+i);
  
    }              
         
}