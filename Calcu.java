/*write a menu driven program to do the multiple operation like subtration ,additon ,multiply and divide.*/

import java.util.Scanner;

public class Calcu {
	public static void main(String[] args){
		Scanner s = new Scanner(System.in);
		int x,b;
		System.out.println("enter a number");
		x = s.nextInt();
		System.out.println("enter a number");
		b = s.nextInt();
		
		
		
		System.out.println("preess 1 to add");
		System.out.println("preess 2 to multiply");
		System.out.println("preess 3 to subtract");
		System.out.println("preess 4 to divide");
		System.out.println("enter your choice");
		int a= s.nextInt();
		switch (a){
			case 1:
				System.out.println(x+b);
			break;
			case 2:
				System.out.println(x*b);
			break;
			case 3:
				System.out.println(x-b);
			break;
			case 4:
				int q =x/b;
				int r =a%b;
				System.out.println("q"+q);
				System.out.println("r"+r);
			break;
			default:
				System.out.println("invalid choice");
		}
	}
}