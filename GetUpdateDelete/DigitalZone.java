class DigitalZone
{
	String laptopBrandNames[] = new String[6];
	int index;
	
	public boolean addLaptopBrandNames(String brandName)
	{
		
		boolean isAddedBrandNames = false;
		if(index < laptopBrandNames.length){
		if(brandName != null && !brandName.isEmpty())
		{
			laptopBrandNames[index++] = brandName;
			isAddedBrandNames = true;
		}else
			System.out.println(brandName + "is not valid");
		}else
			System.out.println("This laptop Brand are not available...right now");
		
		return isAddedBrandNames;	
	}
	
	public void getLaptopBrandNames()
	{
		System.out.println("Laptop Brand Names are....");
		for(String names : laptopBrandNames)
		System.out.println(names);
	}
	
	public String getLaptopByName(String brandName)
	{
		String name=null;
		for(String brand:laptopBrandNames)
		{
			if(brand==brandName)
			{
				name=brand;
				break;
			}
		}
		if(name==null)
			System.out.println(brandName+" not found");
		
		return name;
	}
	
	
	public boolean updateLaptop(String existingBrand,String updatedBrand)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<laptopBrandNames.length;index++)
		{
			if(laptopBrandNames[index]==existingBrand)
			{
				laptopBrandNames[index]=updatedBrand;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingBrand+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deleteLaptop(String deleteBrand)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<laptopBrandNames.length;index++)
		{
			if(laptopBrandNames[index]==deleteBrand)
			{
				laptopBrandNames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteBrand+" not found");
		
		return isDeleted;
	}
}