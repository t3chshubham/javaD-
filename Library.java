import java.util.Scanner;
public class Library{ 
     static Scanner sc=new Scanner(System.in);
     static Books[] blist=new Books[50];
     static int count=0;
     
     //method to add books
     public static void addBooks(){
            sc.nextLine();
            System.out.println("......adding the books.....");

            System.out.print("\n Enter book id: ");
            String bookId=sc.nextLine();

            System.out.print("\n Enter book Name: ");
            String bookName=sc.nextLine();

            System.out.print("\n Price: ");
            float price=sc.nextFloat();
			  s.nextLine();

            System.out.print("\n Author: ");
            String author=sc.nextLine();

            System.out.print("\n Publish Date: ");
            String publishDate=sc.nextLine();

            Books b=new Books(bookId, bookName, price, author, publishDate);
            blist[count]=b;
            count++;
            System.out.println("\n Book has been added succesfully!");
     }

     //method to delete books
     public static void updateBooks(){
            System.out.println("upadating the books.....");
     }

     //method to update books
     public static void deleteBooks(){
            System.out.println("deleting the books.....");
			System.out.println("eneter the bokk id ot update");			String bookId  = sc.nextLine()
	     }

     //methods to display books
     public static void viewBooks(){
            System.out.println("view books.....");			for(Books b.blist){
				b.displaybookDetails();
			}
     }

     //main method: menu
     public static void main(String[] args){
         System.out.println("\n------------Welcome to Library Management System---------");
         int choice;

         do{
             System.out.println("\nPress 1: to add books");
	     System.out.println("Press 2: to update books");
	     System.out.println("Press 3: to view books");
	     System.out.println("Press 4: to delete books");
	     System.out.println("Press 5: to exit");
             System.out.print("Enter your choice: ");
             choice=sc.nextInt();

             switch(choice){
                 case 1:
                       //call the method to add books
                       addBooks();
                       break;
                 case 2:
                       //call the method to update books
                       updateBooks();
                       break;
                 case 3:
                       //call the method to view books
                       viewBooks();
                       break;
                 case 4:
                       //call the method to delete books
                       deleteBooks();
                       break;
                 case 5: 
                       System.out.println("Exiting.... Thank you for using Library Management System");
                       break;
                 default: 
                       System.out.println("Invalid Input!");

             }

         }while(choice !=5);

     }


}