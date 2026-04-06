class HungamaExecutor
{
	public static void main(String[]exe)
	{
	Hungama names = new Hungama();
	
	boolean added = names.addShowNames("Shin Chan");
	System.out.println(added);
	
	added = names.addShowNames("Doraemon");
	System.out.println(added);
	
	added = names.addShowNames("Pokemon");
	System.out.println(added);
	
	added = names.addShowNames("Chhota Bheem");
	System.out.println(added);
	
	added = names.addShowNames("Motu Patlu");
	System.out.println(added);
	
	added = names.addShowNames("Roll No.21");
	System.out.println(added);
	
	added = names.addShowNames("Little Singham");
	System.out.println(added);
	
	added = names.addShowNames("Rudra : Boom Chik Chik Boom");
	System.out.println(added);
	
	added = names.addShowNames("Oggy and the Cockroaches");
	System.out.println(added);
	
	added = names.addShowNames("The Jungle Book");
	System.out.println(added);
	
	added = names.addShowNames("Aladdin");
	System.out.println(added);
	
	added = names.addShowNames("Hero");
	System.out.println(added);
	
	added = names.addShowNames("Baalveer");
	System.out.println(added);
	
	added = names.addShowNames("Shaktimaan");
	System.out.println(added);
	
	names.getShowNames();
	}
}