class Salon
{
	String Services[] = new String[7];
	int index;
	
	public boolean addServices(String services)
	{
		boolean isAddedServices = false;
		if(services != null && !services.isEmpty())
		{
			Services[index++] = services;
			isAddedServices = true;
		}
		else
			System.out.println(services +"is not available");
		return isAddedServices;
	}
	
	public void getServices()
	{
		System.out.println("Salon Services are");
		for(String service : Services)
		System.out.println(service);
	}
	
	public String getServiceByName(String serviceName)
	{
		String name=null;
		for(String service:Services)
		{
			if(service==serviceName)
			{
				name=service;
				break;
			}
		}
		if(name==null)
			System.out.println(serviceName+" not found");
		
		return name;
	}
	
	
	public boolean updateService(String existingService,String updatedService)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<Services.length;index++)
		{
			if(Services[index]==existingService)
			{
				Services[index]=updatedService;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingService+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deleteService(String deleteService)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<Services.length;index++)
		{
			if(Services[index]==deleteService)
			{
				Services[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteService+" not found");
		
		return isDeleted;
	}
}