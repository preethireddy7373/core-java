class Amazon
{
	String CategoryNames[] = new String[21];
	int index;
	
	
	public boolean addCategoryNames(String categoryName)
	{
	boolean isAddedCategoryNames = false;
	if(categoryName != null && !categoryName.isEmpty()){
		CategoryNames[index++] = categoryName;
		isAddedCategoryNames = true;
	}else
		System.out.println(categoryName +"is not valid");
	return isAddedCategoryNames;
	}
	
	public void getCategoryNames()
	{
		System.out.println("\nAmazon Category Names are...");
		for(String names : CategoryNames)
		System.out.println(names);
	}
	
	
	public String getIceCreamsByName(String iceCreamName)
	{
		String name = null;
		for(String iceCream : iceCreams){
			if(iceCream == iceCreamName){
				name = iceCream;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ iceCreamName +" is not found ");
			
		return name;			
	}
	
	
	public boolean updateIceCream(String existingIceCreamName, String updatedIceCreamName)
	{
		boolean isIceCreamUpdated = false;
		for(int index=0; index<iceCreams.length; index++)
		{
			if(iceCreams[index] == existingIceCreamName)
			{
				iceCreams[index] = updatedIceCreamName;
				isIceCreamUpdated = true;
			}
		}
		if(isIceCreamUpdated == false)
		{
			System.out.println(existingIceCreamName + " is not found ");
		}
		
		return isIceCreamUpdated;
	
	
	
}