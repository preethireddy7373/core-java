class Olympic
{
	String SportsNames[] = new String[11];
	int index;
	
	public boolean addSportsNames(String sportsName)
	{
		boolean isAddedSportsNames = false;
		if(sportsName != null && !sportsName.isEmpty())
		{
			SportsNames[index++] = sportsName;
			isAddedSportsNames = true;
		}
		else
			System.out.println(sportsName +"is not valid");
		return isAddedSportsNames;
	}
	
	public void getSportsNames()
	{
		System.out.println("Sports are registered in Olympic are...");
		for(String names : SportsNames)
		System.out.println(names);
	}
	
	public String getSportByName(String sportName)
	{
		String name=null;
		for(String sport:SportsNames)
		{
			if(sport==sportName)
			{
				name=sport;
				break;
			}
		}
		if(name==null)
			System.out.println(sportName+" not found");
		
		return name;
	}
	
	
	public boolean updateSport(String existingSport,String updatedSport)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<SportsNames.length;index++)
		{
			if(SportsNames[index]==existingSport)
			{
				SportsNames[index]=updatedSport;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingSport+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deleteSport(String deleteSport)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<SportsNames.length;index++)
		{
			if(SportsNames[index]==deleteSport)
			{
				SportsNames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteSport+" not found");
		
		return isDeleted;
	}
	
}