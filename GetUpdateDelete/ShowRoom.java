class ShowRoom
{
	String ManagerNames[] = new String[8];
	int index;
	
	public boolean addManagerNames(String managerName)
	{
		boolean isAddedManagerNames = false;
		if(managerName != null && !managerName.isEmpty())
		{
			ManagerNames[index++] = managerName;
			isAddedManagerNames = true;
		}
		else
			System.out.println(managerName +"is not valid");
		return isAddedManagerNames;
	}
	
	public void getManagerNames()
	{
		System.out.println("Salon Services are...");
		for(String names : ManagerNames)
		System.out.println(names);
	}
	
	public String getManagerByName(String managerName)
	{
		String name=null;
		for(String manager:ManagerNames)
		{
			if(manager==managerName)
			{
				name=manager;
				break;
			}
		}
		if(name==null)
			System.out.println(managerName+" not found");
		
		return name;
	}
	
	
	public boolean updateManager(String existingManager,String updatedManager)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<ManagerNames.length;index++)
		{
			if(ManagerNames[index]==existingManager)
			{
				ManagerNames[index]=updatedManager;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingManager+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deleteManager(String deleteManager)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<ManagerNames.length;index++)
		{
			if(ManagerNames[index]==deleteManager)
			{
				ManagerNames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteManager+" not found");
		
		return isDeleted;
	}
}