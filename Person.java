//implementation on encapsulatiuon

public class Person{
	private String name;
	private String add;
	private String emial;
	private boolean bankblc;

//constructor

public void Person(String name,String add, String email,boolean bankblc){
	this.name = name;
	this.add = add;
	this.email = email;
	this.bankblc = bankblc;
}



//getter setter method
public String getname(){
	return name;
}
public void setName(String name){
	this.name = name;
}
public String getadd(){
	return add;
}
public void setadd(String add){
	this.add = add;
}
public String getemail(){
	return email;
}

public void setemail(String email){
	this.email = email;
}

public boolean getbankblc(){
	return bankblc;
}

public void setbankblc(boolean bankblc){
	this.bankblc = bankblc;
}

}
