class Hungama
{
	String showNames[] = new String[14];
	int index;
	
	public boolean addShowNames(String showName)
	{
	boolean isAddedShowNames = false;
	if(showName != null && !showName.isEmpty()){
		showNames[index++] = showName;
		isAddedShowNames = true;
	}else
		System.out.println(showName +"is not valid");
	return isAddedShowNames;
	}
	
	public void getShowNames()
	{
		System.out.println("\nHungama Show Names are...");
		for(String names : showNames)
		System.out.println(names);
	}
}