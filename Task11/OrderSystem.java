class OrderSystem
{
	public static void takeOrder()
	{
		InventoryCheck.validate();
		System.out.println("Order Received");
	}
}
