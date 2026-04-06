class Library
{
	String BookNames[] = new String[13];
	int index;
	
	public boolean addBookNames(String bookName)
	{
	boolean isAddedBookNames = false;
	if(bookName != null && !bookName.isEmpty())
	{
		BookNames[index++] = bookName;
		isAddedBookNames = true;
	}else
		System.out.println(bookName +"is not valid");
	return isAddedBookNames;
	}
	
	public void getBookNames()
	{
		System.out.println("\nBook are available in Library are...");
		for(String names : BookNames)
		System.out.println(names);
	}
}