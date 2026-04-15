class SouthIndia
{
	String AirportNames[] = new String[9];
	int index;
	
	public boolean addAirportNames(String airportName)
	{
		boolean isAddedAirportNames = false;
		if(airportName != null && !airportName.isEmpty())
		{
			AirportNames[index++] = airportName;
			isAddedAirportNames = true;
		}
		else
			System.out.println(airportName +"is not valid");
		return isAddedAirportNames;
	}
	
	public void getAirportNames()
	{
		System.out.println("South Indian International Airports are...");
		for(String names : AirportNames)
		System.out.println(names);
	}
	
	public String getAirportByName(String airportName)
	{
		String name=null;
		for(String airport:AirportNames)
		{
			if(airport==airportName)
			{
				name=airport;
				break;
			}
		}
		if(name==null)
			System.out.println(airportName+" not found");
		
		return name;
	}
	
	public boolean updateAirport(String existingAirport,String updatedAirport)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<AirportNames.length;index++)
		{
			if(AirportNames[index]==existingAirport)
			{
				AirportNames[index]=updatedAirport;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingAirport+" is not found");
		
		return isUpdated;
	}
	
	public boolean deleteAirport(String deleteAirport)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<AirportNames.length;index++)
		{
			if(AirportNames[index]==deleteAirport)
			{
				AirportNames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteAirport+" not found");
		
		return isDeleted;
	}
}