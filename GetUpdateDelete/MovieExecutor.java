class MovieExecutor
{
	public static void main(String[]exe)
	{
		Movie names = new Movie();
		
		boolean added = names.addCaste("Eleven");
		System.out.println(added);
		
		added = names.addCaste("Mike Wheeler");
		System.out.println(added);
		
		added = names.addCaste("Will Byers");
		System.out.println(added);
		
		added = names.addCaste("Lucas Sinclair");
		System.out.println(added);
		
		added = names.addCaste("Max Mayfield");
		System.out.println(added);
		
		added = names.addCaste("Dustin hende");
		System.out.println(added);
		
		added = names.addCaste("Steve Harrinton");
		System.out.println(added);
		
		added = names.addCaste("Jin Hopper");
		System.out.println(added);
		
		added = names.addCaste("Robbin Buckley");
		System.out.println(added);
		
		names.getCaste();
		
		String caste=names.getCasteByName("Eleven");
		System.out.println(caste+" is available");

		boolean updated=names.updateCaste("Max Mayfield","Max");
		System.out.println(updated);

		names.getCaste();

		boolean deleted=names.deleteCaste("Will Byers");
		System.out.println(deleted);

		names.getCaste();
	}
}