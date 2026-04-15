class Pasta 
{
    String ingredients[] = new String[10];
    int index;

    public boolean addIngredient(String item)
	{
        if (item != null && !item.isEmpty()) 
		{
            if (index < ingredients.length) 
			{
                ingredients[index++] = item;
                return true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(item + " is invalid");
        }
        return false;
    }

    public void getIngredients() 
	{
        System.out.println("Pasta Ingredients:");
        for (String i : ingredients) 
		{
            if (i != null) {
                System.out.println(i);
            }
        }
    }

    public String getIngredientByName(String name) 
	{
        for (String i : ingredients) 
		{
            if (i != null && i.equals(name)) 
			{
                return i;
            }
        }
        System.out.println(name + " is not found");
        return null;
    }

    public boolean updateIngredient(String oldName, String newName)
	{
        for (int i = 0; i < ingredients.length; i++)
			{
            if (ingredients[i] != null && ingredients[i].equals(oldName)) 
			{
                ingredients[i] = newName;
                return true;
            }
        }
        System.out.println(oldName + " is not found");
        return false;
    }

    public boolean deleteIngredient(String name) 
	{
        for (int i = 0; i < ingredients.length; i++) 
		{
            if (ingredients[i] != null && ingredients[i].equals(name))
				{

                for (int j = i; j < ingredients.length - 1; j++) 
				{
                    ingredients[j] = ingredients[j + 1];
                }
                ingredients[ingredients.length - 1] = null;

                return true;
            }
        }
        System.out.println(name + " is not found");
        return false;
    }
}