class PetShopExecutor
{
	public static void main(String[]exe)
	{
	PetShop names = new PetShop();
	
	boolean added = names.addAccessories("Food Bowl");
	System.out.println(added);
	
	added = names.addAccessories("Water Bowl");
	System.out.println(added);
	
	added = names.addAccessories("Automatic Feeder");
	System.out.println(added);
	
	added = names.addAccessories("Water Dispenser");
	System.out.println(added);
	
	added = names.addAccessories("Pet Bed");
	System.out.println(added);
	
	added = names.addAccessories("Blanket");
	System.out.println(added);
	
	added = names.addAccessories("Pet House");
	System.out.println(added);
	
	added = names.addAccessories("Cage");
	System.out.println(added);
	
	added = names.addAccessories("Brush");
	System.out.println(added);
	
	added = names.addAccessories("Nail Clipper");
	System.out.println(added);
	
	added = names.addAccessories("Pet Shampoo");
	System.out.println(added);
	
	added = names.addAccessories("Towels");
	System.out.println(added);
	
	added = names.addAccessories("Collar");
	System.out.println(added);
	
	added = names.addAccessories("Leash");
	System.out.println(added);
	
	added = names.addAccessories("Harness");
	System.out.println(added);
	
	added = names.addAccessories("Pet Carrier");
	System.out.println(added);
	
	names.getAccessories();
	}
}