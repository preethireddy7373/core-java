class Course
{
	String technologyNames[] = new String[15];
	int index;
	
	public boolean addTechnologyNames(String technologyName)
	{
	boolean isAddedTechnologyNames = false;
	if(technologyName != null && !technologyName.isEmpty()){
		technologyNames[index++] = technologyName;
		isAddedTechnologyNames = true;
	}else
		System.out.println(technologyName +"is not valid");
	return isAddedTechnologyNames;
	}
	
	public void getTechnologyNames()
	{
		System.out.println("\nTechnology Names in this course (JAVA) are...");
		for(String names : technologyNames)
		System.out.println(names);
	}
}