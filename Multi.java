//wap to display the mutliplication table of given input


public class Multi{
	public static void main(String[] args){
		int a=4;
		int i = 1;
		do{
			int b = a*i;
			System.out.println(a+"*"+i+"="+b);
			i = i +1;
		}while(i<=10);
	}
}