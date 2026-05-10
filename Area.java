public class Area{
	public double circle(double r){
		return 3.14*r*r;
	}
	public int rectangle(int l,int w){
		return l * w;
	}
	public int trapizum(int a,int h,int b){
		return (a+h)*b;
	}
	public static void main(String[] args){
		Area area= new Area();

		System.out.println("the area of a circle is:"+area.circle(2));
		System.out.println("the area of a rectange is:"+area.rectangle(2,3));
       	System.out.println("the area of a trapizium is:"+area.trapizum(2,3,2));
				
	}
}