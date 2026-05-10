/*Write a  java progam to display the corresponding grade based on the value of marks percentage, consider the following criteria*/

public class Percent{
	public static void main(String[] args){
	float a=1.456f;
	if(a >= 90){
			System.out.println("A");
		}
	else if(a >= 75 && a<=90) {
			System.out.println("B");
		}
	else if(a >= 60 && a<=75){
			System.out.println("C");
		}
	else if(a >= 50 && a <= 60){
			System.out.println("B");
		}
	else{
			System.out.println("G");
		}
	}
}