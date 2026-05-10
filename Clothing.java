public class Clothing extends Product{
	private String size;
	private String fabric;

	//constructor 
	public Clothing(String name,floatprice,String size,String fabric){
		super(name,price);
		this.size=size
		this.fabric=fabric;
	}

	//setter
	public void setsize(String size){
		this.size=size;
	}
	
	public void setfabric(String fabric){
		this.fabric=fabric;
	}

	//getter
	public void getsize(String size){
		return size;
	}
	
	public void getfabric(String fabric){
		return fabric;
	}
}
}