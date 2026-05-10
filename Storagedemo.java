Public class StorageDemo{
	public static void main(String[] arg){
		Storage cloud = new CloudStorage();
		cloud.storeData("User profile data")
		Storage local = new LocalStorage();
		local.storeData("Application settings");
	}	
}