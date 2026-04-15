class StateElection
{
	String PartyNames[] = new String[9];
	int index;
	
	public boolean addPartyNames(String partyName)
	{
		boolean isAddedPartyNames = false;
		if(partyName != null && !partyName.isEmpty())
		{
			PartyNames[index++] = partyName;
			isAddedPartyNames = true;
		}
		else
			System.out.println(partyName +"is not valid");
		return isAddedPartyNames;
	}
	
	public void getPartyNames()
	{
		System.out.println("\nState Election Party Names are...");
		for(String names : PartyNames)
		System.out.println(names);
	}
	
	public String getPartyByName(String partyName)
	{
		String name=null;
		for(String party:PartyNames)
		{
			if(party==partyName)
			{
				name=party;
				break;
			}
		}
		if(name==null)
			System.out.println(partyName+" not found");
		
		return name;
	}
	
	public boolean updateParty(String existingParty,String updatedParty)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<PartyNames.length;index++)
		{
			if(PartyNames[index]==existingParty)
			{
				PartyNames[index]=updatedParty;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingParty+" is not found");
		
		return isUpdated;
	}
	
	public boolean deleteParty(String deleteParty)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<PartyNames.length;index++)
		{
			if(PartyNames[index]==deleteParty)
			{
				PartyNames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteParty+" not found");
		
		return isDeleted;
}
}