class OrderSystem 
{
	public static void sendToKitchen()
	{
		System.out.println("Sending order to kitchen");
		kitchen.receivedOrder();
	}
}