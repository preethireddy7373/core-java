class AmazonExecutor
{
	public static void main(String[]exe)
	{
	Amazon names = new Amazon();
	
	boolean added = names.addCategoryNames("Electronics");
	System.out.println(added);
	
	added = names.addCategoryNames("Computers");
	System.out.println(added);
	
	added = names.addCategoryNames("Home & Kitchen");
	System.out.println(added);
	
	added = names.addCategoryNames("Kitchen & Dining");
	System.out.println(added);
	
	added = names.addCategoryNames("Furniture");
	System.out.println(added);
	
	added = names.addCategoryNames("Clothing");
	System.out.println(added);
	
	added = names.addCategoryNames("Shoes & Footwear");
	System.out.println(added);
	
	added = names.addCategoryNames("Watches");
	System.out.println(added);
	
	added = names.addCategoryNames("Jewelry");
	System.out.println(added);
	
	added = names.addCategoryNames("Luggage & Bags");
	System.out.println(added);
	
	added = names.addCategoryNames("Grocery & Gourmet Foods");
	System.out.println(added);
	
	added = names.addCategoryNames("Beauty & Grooming");
	System.out.println(added);
	
	added = names.addCategoryNames("Baby Products");
	System.out.println(added);
	
	added = names.addCategoryNames("Per Supplies");
	System.out.println(added);
	
	added = names.addCategoryNames("Books");
	System.out.println(added);
	
	added = names.addCategoryNames("Toys");
	System.out.println(added);
	
	added = names.addCategoryNames("Games Tools");
	System.out.println(added);
	
	added = names.addCategoryNames("Sports & Fitness");
	System.out.println(added);
	
	added = names.addCategoryNames("Automotive");
	System.out.println(added);
	
	added = names.addCategoryNames("Industrial & Scientific");
	System.out.println(added);
	
	added = names.addCategoryNames("Health & Personal Care");
	System.out.println(added);
	
	names.getCategoryNames();
	}
}