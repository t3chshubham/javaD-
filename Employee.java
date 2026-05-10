public class Employee{
	String empCode;
	String name;
	float salary;
	float workinhours;

//constructor

	public Employee(String empCode,String name,float salary,float workinhour){
	this.empCode = empCode;
	this.name = name;
	this.salary = salary;
	this.workinHour=workinhour;
	}


	public void displaydetails(){
		System.out.println("Employee Code:"+empCode);
		System.out.println("Name:"+name)	;			System.out.println("Salary:"+salary)		System.out.println("workinghour:"+workinhour);	
	}
}