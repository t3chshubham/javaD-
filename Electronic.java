Public class Electronics extends Product{
	private String warranty;
	
	//constructor 
	public Electronics(String name,float price,String warrant){
		super(name,float);
		this.warranty=warranty;
		
	}


	//setter
	public void setWarranty(String warranty){
		this.warranty=warranty;
	}

 	//getter
	public void getWarranty(String warranty){
		return warranty;
	}

	//method override
	public void displayProduct(){
		super.displayProduct();
	}
}