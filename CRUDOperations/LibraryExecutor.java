class LibraryExecutor
{
	public static void main(String[]exe)
	{
	Library names = new Library();
	
	boolean added = names.addBookNames("Shimoga");
	System.out.println(added);
	
	added = names.addBookNames("Chikkamangalur");
	System.out.println(added);
	
	added = names.addBookNames("Hassan");
	System.out.println(added);
	
	added = names.addBookNames("Nandi Hill");
	System.out.println(added);
	
	added = names.addBookNames("Deviramma Temple");
	System.out.println(added);
	
	added = names.addBookNames("Jog Falls");
	System.out.println(added);
	
	added = names.addBookNames("goa");
	System.out.println(added);
	
	added = names.addBookNames("Kalle thigri");
	System.out.println(added);
	
	added = names.addBookNames("Mulayan giri Mountain");
	System.out.println(added);
	
	added = names.addBookNames("Yethina Bujja");
	System.out.println(added);
	
	added = names.addBookNames("Sakleshpur");
	System.out.println(added);
	
	added = names.addBookNames("Hampi");
	System.out.println(added);
	
	added = names.addBookNames("Chamundi Betta");
	System.out.println(added);
		
	names.getBookNames();
	}
}