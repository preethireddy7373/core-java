class PetShop
{
	String accessories[] = new String[16];
	int index;
	
	public boolean addAccessories(String accessory)
	{
	boolean isAddedAccessories = false;
	if(accessory != null && !accessory.isEmpty()){
		accessories[index++] = accessory;
		isAddedAccessories = true;
	}else
		System.out.println(accessory +"is not valid");
	return isAddedAccessories;
	}
	
	public void getAccessories()
	{
		System.out.println("\nPetShop accessories are...");
		for(String names : accessories)
		System.out.println(names);
	}
}