//method overloading
public class Calculator{
	public int sum(int a,int b){
		return a + b;
	}
	public int sum(int a,int b,int c){
		return a + b + c;
	}
	public float sum(float a, float b){
		return a+b;
	}
	public static void main(String[] args){
		Calculator cal=new Calculator();
		System.out.println("the sum of two numebrs is "+cal.sum(2,3));
		System.out.println("the sum of three numebrs is "+cal.sum(2,3,4));
		System.out.println("the sum of decimal numebrs is "+cal.sum(2.5f,3.2f));
	
	}
}