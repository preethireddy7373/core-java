class DispatchVehicle 
{
	public static void outOfDelivery()
	{
		DeliveryAgent.reachDoorStep();
		System.out.println("Out of delivery");
	}
}