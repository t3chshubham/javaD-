/*create a program take a user input for the product name,quantity and price calulate the total cost and display the reasult*/
import java.util.Scanner;

public class program{
	public static void main(String[] args){
		Scanner s = new Scanner(System.in);
		String productname;
		int quantity;
		float price,Tprice;
		System.out.println("Enter the productname");
		productname = s.nextLine();

		System.out.println("Enter the quantity");
		quantity = s.nextInt();

		System.out.println("Enter the price");
		price= s.nextInt();

		Tprice = quantity * price;
		
		System.out.println("Product name\t Quantity \tprice \tTotal");
System.out.println("----------\t -----------\t---------- \t------------------");
		System.out.println(productname+"\t" +quantity+"\t" +price+ "\t" +Tprice);

	}
}