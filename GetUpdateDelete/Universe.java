class Universe
{
	String Galaxies[] = new String[11];
	int index;
	
	public boolean addGalaxiesInfo(String galaxie)
	{
		boolean isAddedGalaxies = false;
		if(galaxie != null && !galaxie.isEmpty())
		{
			Galaxies[index++] = galaxie;
			isAddedGalaxies = true;
		}
		else
			System.out.println(galaxie +"is not valid");
		return isAddedGalaxies;
	}
	
	public void getGalaxiesInfo()
	{
		System.out.println("\nGalaxies in Universe are...");
		for(String names : Galaxies)
		System.out.println(names);
	}
	
	public String getGalaxyByName(String galaxyName)
	{
		String name=null;
		for(String galaxy:Galaxies)
		{
			if(galaxy==galaxyName)
			{
				name=galaxy;
				break;
			}
		}
		if(name==null)
			System.out.println(galaxyName+" not found");
		
		return name;
	}
	
	public boolean updateGalaxy(String existingGalaxy,String updatedGalaxy)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<Galaxies.length;index++)
		{
			if(Galaxies[index]==existingGalaxy)
			{
				Galaxies[index]=updatedGalaxy;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingGalaxy+" is not found");
		
		return isUpdated;
	}
	
	public boolean deleteGalaxy(String deleteGalaxy)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<Galaxies.length;index++)
		{
			if(Galaxies[index]==deleteGalaxy)
			{
				Galaxies[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteGalaxy+" not found");
		
		return isDeleted;
	}
}