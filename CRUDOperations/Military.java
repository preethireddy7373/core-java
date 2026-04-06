class Military
{
	String weaponNames[] = new String[21];
	int index;
	
	public boolean addWeaponNames(String weaponName)
	{
	boolean isAddedWeaponNames = false;
	if(weaponName != null && !weaponName.isEmpty())
	{
		weaponNames[index++] = weaponName;
		isAddedWeaponNames = true;
	}else
		System.out.println(weaponName +"is not valid");
	return isAddedWeaponNames;
	}
	
	public void getWeaponNames()
	{
		System.out.println("\nMilitary weapon Names are...");
		for(String names : weaponNames)
		System.out.println(names);
	}
}