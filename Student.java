//-create a Student class with fields name ,roll no. and grade.
//-add a method displayDeafult() to point the student information
//-create an object of the student class in the main method of another class Main.java,then call the displayDetails().

public class Student{
	String name;
	int rollno;
	String grade;
	 //constructor
	public Student(String name,int rollno,String grade){
		this.name = name;
		this.rollno = rollno;
		this.grade = grade;
	}

	//method to display details
	public void displayDetails(){
		System.out.println("name:"+name);
		System.out.println("Roll no:"+rollno);
		System.out.println("grade:"+grade); 
	}
}