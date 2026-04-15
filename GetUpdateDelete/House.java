class House
{
	String indoorGames[] = new String[6];
	int index;
	
	public boolean addIndoorGames(String indoorGame)
	{
		boolean isAddedIndoorGames = false;
		if(index < indoorGames.length)
		{
			if(indoorGame != null && !indoorGame.isEmpty())
			{
				indoorGames[index++] = indoorGame;
				isAddedIndoorGames = true;
			}else	
				System.out.println(indoorGame + "is not available");
		}else
			System.out.println("This Indoor Games are not playing in this House");
		return isAddedIndoorGames;	
	}
	
	public void getIndoorGames()
	{
		System.out.println("Indoor Games in this House are:");
		for(String games : indoorGames)
		System.out.println(games);
	}
	
	public String getIndoorGameByName(String gameName)
	{
		String name=null;
		for(String game:indoorGames)
		{
			if(game==gameName)
			{
				name=game;
				break;
			}
		}
		if(name==null)
			System.out.println(gameName+" not found");
		
		return name;
	}
	
	
	public boolean updateIndoorGame(String existingGame,String updatedGame)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<indoorGames.length;index++)
		{
			if(indoorGames[index]==existingGame)
			{
				indoorGames[index]=updatedGame;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingGame+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deleteIndoorGame(String deleteGame)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<indoorGames.length;index++)
		{
			if(indoorGames[index]==deleteGame)
			{
				indoorGames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteGame+" not found");
		
		return isDeleted;
	}
}