class MedicalShop
{
	String MedicineNames[] = new String[10];
	int index;
	
	public boolean addMedicineNames(String medicineName)
	{
		boolean isAddedMedicineNames = false;
		if(medicineName != null && !medicineName.isEmpty())
		{
			MedicineNames[index++] = medicineName;
			isAddedMedicineNames = true;
		}
		else
			System.out.println(medicineName +"is not valid");
		return isAddedMedicineNames;
	}
	
	public void getMedicineNames()
	{
		System.out.println("Medicine are available in Medical Shop are");
		for(String names : MedicineNames)
		System.out.println(names);
	}
	
	public String getMedicineByName(String medicineName)
	{
		String name=null;
		for(String medicine:MedicineNames)
		{
			if(medicine==medicineName)
			{
				name=medicine;
				break;
			}
		}
		if(name==null)
			System.out.println(medicineName+" not found");
		
		return name;
	}
	
	
	public boolean updateMedicine(String existingMedicine,String updatedMedicine)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<MedicineNames.length;index++)
		{
			if(MedicineNames[index]==existingMedicine)
			{
				MedicineNames[index]=updatedMedicine;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingMedicine+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deleteMedicine(String deleteMedicine)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<MedicineNames.length;index++)
		{
			if(MedicineNames[index]==deleteMedicine)
			{
				MedicineNames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteMedicine+" not found");
		
		return isDeleted;
	}
}