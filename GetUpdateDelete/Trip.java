class Trip
{
	String Places[] = new String[13];
	int index;
	
	public boolean addPlaces(String place)
	{
		boolean isAddedPlaces = false;
		if(place != null && !place.isEmpty())
		{
			Places[index++] = place;
			isAddedPlaces = true;
		}
		else
			System.out.println(place +"is not valid");
		return isAddedPlaces;
	}
	
	public void getPlaces()
	{
		System.out.println("\nTrip Places are...");
		for(String names : Places)
		System.out.println(names);
	}
	
	public String getPlaceByName(String placeName)
	{
		String name=null;
		for(String place:Places)
		{
			if(place==placeName)
			{
				name=place;
				break;
			}
		}
		if(name==null)
			System.out.println(placeName+" not found");
		
		return name;
	}
	
	public boolean updatePlace(String existingPlace,String updatedPlace)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<Places.length;index++)
		{
			if(Places[index]==existingPlace)
			{
				Places[index]=updatedPlace;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingPlace+" is not found");
		
		return isUpdated;
	}
	
	public boolean deletePlace(String deletePlace)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<Places.length;index++)
		{
			if(Places[index]==deletePlace)
			{
				Places[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deletePlace+" not found");
		
		return isDeleted;
	}
}