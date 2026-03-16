class CarrierService
{
	public static void pickUpPackage()
	{
		HubRouter.sortToZipCode();
		System.out.println("packaged pick by carrier");
	}
}