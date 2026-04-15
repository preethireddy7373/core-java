class Maggie
{
	String Ingredients[] = new String[12];
	int index;
	
	public boolean addIngredients(String ingredient)
	{
		boolean isAddedIngredients = false;
		if(ingredient != null && !ingredient.isEmpty())
			{
				Ingredients[index++] = ingredient;
				isAddedIngredients = true;
			}
		else
			System.out.println(ingredient +"is not valid");
		return isAddedIngredients;
	}
	
	public void getIngredients()
	{
		System.out.println("Maggie Ingredients are...");
		for(String names : Ingredients)
		System.out.println(names);
	}
	public String getIngredientByName(String ingredientName)
	{
		String name=null;
		for(String ingredient:Ingredients)
		{
			if(ingredient==ingredientName)
			{
				name=ingredient;
				break;
			}
		}
		if(name==null)
			System.out.println(ingredientName+" not found");
		
		return name;
	}
	
	
	public boolean updateIngredient(String existingIngredient,String updatedIngredient)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<Ingredients.length;index++)
		{
			if(Ingredients[index]==existingIngredient)
			{
				Ingredients[index]=updatedIngredient;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingIngredient+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deleteIngredient(String deleteIngredient)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<Ingredients.length;index++)
		{
			if(Ingredients[index]==deleteIngredient)
			{
				Ingredients[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteIngredient+" not found");
		
		return isDeleted;
	}
}