class Spotify
{
	String SongsNames[] = new String[10];
	int index;
	
	public boolean addSongsNames(String songsName)
	{
		boolean isAddedSongsNames = false;
		if(songsName != null && !songsName.isEmpty())
		{
			SongsNames[index++] = songsName;
			isAddedSongsNames = true;
		}
		else
			System.out.println(songsName +"is not valid");
		return isAddedSongsNames;
	}
	
	public void getSongsNames()
	{
		System.out.println("Songes are available in Spotify are...");
		for(String names : SongsNames)
		System.out.println(names);
	}

	public String getSongByName(String songName)
	{
		String name=null;
		for(String song:SongsNames)
		{
			if(song==songName)
			{
				name=song;
				break;
			}
		}
		if(name==null)
			System.out.println(songName+" not found");
		
		return name;
	}
	
	public boolean updateSong(String existingSong,String updatedSong)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<SongsNames.length;index++)
		{
			if(SongsNames[index]==existingSong)
			{
				SongsNames[index]=updatedSong;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingSong+" is not found");
		
		return isUpdated;
	}
	
	public boolean deleteSong(String deleteSong)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<SongsNames.length;index++)
		{
			if(SongsNames[index]==deleteSong)
			{
				SongsNames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteSong+" not found");
		
		return isDeleted;
	
	}
}