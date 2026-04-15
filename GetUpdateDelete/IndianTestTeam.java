class IndianTestTeam
{
	String PlayersNames[] = new String[11];
	int index;
	
	public boolean addPlayersNames(String playersName)
	{
	boolean isAddedPlayersNames = false;
	if(playersName != null && !playersName.isEmpty()){
		PlayersNames[index++] = playersName;
		isAddedPlayersNames = true;
	}else
		System.out.println(playersName +"is not valid");
	return isAddedPlayersNames;
	}
	
	public void getPlayersNames()
	{
		System.out.println("Indian Test Team Players Names are");
		for(String names : PlayersNames)
		System.out.println(names);
	}
	
	public String getPlayerByName(String playerName)
	{
		String name=null;
		for(String player:PlayersNames)
		{
			if(player==playerName)
			{
				name=player;
				break;
			}
		}
		if(name==null)
			System.out.println(playerName+" not found");
		
		return name;
	}
	
	
	public boolean updatePlayer(String existingPlayer,String updatedPlayer)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<PlayersNames.length;index++)
		{
			if(PlayersNames[index]==existingPlayer)
			{
				PlayersNames[index]=updatedPlayer;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingPlayer+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deletePlayer(String deletePlayer)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<PlayersNames.length;index++)
		{
			if(PlayersNames[index]==deletePlayer)
			{
				PlayersNames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deletePlayer+" not found");
		
		return isDeleted;
	}
}