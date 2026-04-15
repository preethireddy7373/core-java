class Amazon
{
	String CategoryNames[] = new String[21];
	int index;
	
	
	public boolean addCategoryNames(String categoryName)
	{
	boolean isAddedCategoryNames = false;
	if(categoryName != null && !categoryName.isEmpty())
	{
		CategoryNames[index++] = categoryName;
		isAddedCategoryNames = true;
	}else
		System.out.println(categoryName +"is not valid");
	return isAddedCategoryNames;
	}
	
	public void getCategoryNames()
	{
		System.out.println("Amazon Category Names are...");
		for(String names : CategoryNames)
		System.out.println(names);
	}
	
	
	public String getCategoryByNames(String categoryNamee)
	{
		String name = null;
		for(String category : CategoryNames)
		{
			if(category == categoryNamee)
			{
				name = category;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ categoryNamee +" is not found ");
			
		return name;			
	}
	
	
	public boolean updateCategoryName(String existingCategoryName, String updatedCategoryName)
	{
		boolean isCategoryUpdated = false;
		for(int index=0; index<CategoryNames.length; index++)
		{
			if(CategoryNames[index] == existingCategoryName)
			{
				CategoryNames[index] = updatedCategoryName;
				isCategoryUpdated = true;
			}
		}
		if(isCategoryUpdated == false)
		{
			System.out.println(existingCategoryName + " is not found ");
		}
		
		return isCategoryUpdated;
	}

	public boolean deletecategory(String categoryName)
	{
		boolean isCategoryDeleted = false;

		for(int index = 0; index < CategoryNames.length; index++)
		{
			if(CategoryNames[index] != null && CategoryNames[index].equals(categoryName))
			{
				CategoryNames[index] = null;
				isCategoryDeleted = true;
				break;
			}
		}

		if(isCategoryDeleted == false)
		{
			System.out.println("\n" + categoryName + " is not found");
		}

		return isCategoryDeleted;
	}
}