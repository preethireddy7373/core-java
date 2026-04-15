class Movie
{
	String Caste[] = new String[9];
	int index;
	
	public boolean addCaste(String caste)
	{
		boolean isAddedCaste = false;
		if(caste != null && !caste.isEmpty())
		{
			Caste[index++] = caste;
			isAddedCaste = true;
		}
		else
			System.out.println(caste +"is not valid");
		return isAddedCaste;
	}
	
	public void getCaste()
	{
		System.out.println("Stranger Things Series Caste are");
		for(String names : Caste)
		System.out.println(names);
	}
	
	public String getCasteByName(String casteName)
	{
		String name=null;
		for(String caste:Caste)
		{
			if(caste==casteName)
			{
				name=caste;
				break;
			}
		}
		if(name==null)
			System.out.println(casteName+" not found");
		
		return name;
	}
	
	
	public boolean updateCaste(String existingCaste,String updatedCaste)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<Caste.length;index++)
		{
			if(Caste[index]==existingCaste)
			{
				Caste[index]=updatedCaste;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingCaste+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deleteCaste(String deleteCaste)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<Caste.length;index++)
		{
			if(Caste[index]==deleteCaste)
			{
				Caste[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteCaste+" not found");
		
		return isDeleted;
	}
}