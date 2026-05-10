//wap to display the series of 50,45,40...5

public class Series{
	public static void main(String[] args){
		int n = 50;
		while(n>=5){
			System.out.print(n+", ");
			n-=5;
		}

		System.out.println("  ");
		int x=1;
		int count = 1;

		do{
			System.out.println(x);
			x=x*10+1;
			count++;
		}while(count<=4);
	}
}
