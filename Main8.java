import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
public class Main8{
   static ArrayList<Student> list=new ArrayList<>(); 
   static Scanner sc=new Scanner(System.in);
   public static void main(String[] args){
      
      int choice=0;
    do{
      System.out.println("\n------Student Management System-------");
      System.out.println("Press 1: to add students.");
      System.out.println("Press 2: to view students.");
      System.out.println("Press 3: to delete student.");
      System.out.println("Press 4: to edit students.");
      System.out.println("Press 0: to exit.");
      System.out.print("Enter your choice: ");
      choice=sc.nextInt();
      sc.nextLine();  //
      
      switch(choice){
         case 1: 
              //call the method to add students
              addStudents();
              break;
         case 2:
              // call the method to view the students
              viewStudents();
              break;
         case 3:
              // call the method to delete the students
              deleteStudents();
              break;
         case 4:
              // call the method to edit the students
              editStudents();
              break;
         case 0:
              System.out.println("Thank you! See you soon.");
              break;
         default: 
              System.out.println("Invalid Input!");


      }
    }while(choice!=0);

  }//main method close

   //method to add students
   public static void addStudents(){
       System.out.println("adding students.....");
       System.out.print("Enter Student Name: ");
       String name=sc.nextLine();

       System.out.print("\nEnter Roll No: ");
       int rollNo=sc.nextInt();
       sc.nextLine();  // clears leftover newline from nextInt() to avoid input issues

       System.out.print("\nEnter Grade: ");
       String grade=sc.nextLine();

       Student s=new Student(name, rollNo, grade);       
       list.add(s);
       System.out.println("\nStudent added Successfully!");
       
   }
 
   //method to view students
   public static void viewStudents(){
       System.out.println("------students list.....");
		Iterator<Student> itr=list.iterator();
		while(itr.hasNext()){
			Student s =(Student)itr.next();
			s.displayDetails();
		}
   }

   //method to delete students
   public static void deleteStudents(){
       System.out.println("enter the roll no to delete");
		int rollnotobedeleted= sc.nextInt();
		System.out.println("deleting.....");

		Iterator<Student> itr=list.iterator();
		boolean found = false;
		while(itr.hasNext()){
			Student s = (Student) itr.next();
			if (s.getRollNo()==rollnotobedeleted){
				itr.remove();	
				System.out.println("Student deleted");
				found = true;
				break;
			}
		}
		if (!found ){
			System.out.println("Student not found");
		}
   }

   //method to edit students
   public static void editStudents(){
		System.out.println("enter the roll. no to be changed");
		
       System.out.println("Editing.....");
   }
   
}

class Student {
    private String name;
    private int rollNo;
    private String grade;

    public Student(String name, int rollNo, String grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.grade = grade;
    }

    public void displayDetails() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Grade: " + grade);
    }

    public int getRollNo() {
        return rollNo;
    }
}