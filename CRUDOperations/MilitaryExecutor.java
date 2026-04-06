class MilitaryExecutor
{
	public static void main(String[]exe)
	{
	Military names = new Military();
	
	boolean added = names.addWeaponNames("Sword");
	System.out.println(added);
	
	added = names.addWeaponNames("Dagger");
	System.out.println(added);
	
	added = names.addWeaponNames("Spear");
	System.out.println(added);
	
	added = names.addWeaponNames("Axe");
	System.out.println(added);
	
	added = names.addWeaponNames("Mace");
	System.out.println(added);
	
	added = names.addWeaponNames("Hammer");
	System.out.println(added);
	
	added = names.addWeaponNames("Katana");
	System.out.println(added);
	
	added = names.addWeaponNames("Club");
	System.out.println(added);
	
	added = names.addWeaponNames("Bow");
	System.out.println(added);
	
	added = names.addWeaponNames("Crossbow");
	System.out.println(added);
	
	added = names.addWeaponNames("Sling");
	System.out.println(added);
	
	added = names.addWeaponNames("Blowgun");
	System.out.println(added);
	
	added = names.addWeaponNames("Pistol");
	System.out.println(added);
	
	added = names.addWeaponNames("Revolver");
	System.out.println(added);
	
	added = names.addWeaponNames("Rifle");
	System.out.println(added);
	
	added = names.addWeaponNames("Shotgun");
	System.out.println(added);
	
	added = names.addWeaponNames("Sniper Rifle");
	System.out.println(added);
	
	added = names.addWeaponNames("Mchine Gun");
	System.out.println(added);
	
	added = names.addWeaponNames("Bomb");
	System.out.println(added);
	
	added = names.addWeaponNames("Grenade");
	System.out.println(added);
	
	added = names.addWeaponNames("Rocket Launcher");
	System.out.println(added);
	
	names.getWeaponNames();
	}
}