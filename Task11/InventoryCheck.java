class InventoryCheck
{
	public static void validate()
	{
		WareHouse.fetchFromAisle();
		System.out.println("Inventory Validated");
	}
}