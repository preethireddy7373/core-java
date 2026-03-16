class Speaker
{
static int maxVolume=10;
static int minVolume=0;
static int currentVolume=1;


static boolean powerOn;
static void powerOn(boolean status) 
{
	powerOn=status;
	if(powerOn)
	{
		System.out.println("power is  on");
	}
	else
	{
		System.out.println("power is off");
	}
}
static void increaseVolume()
{
	if(powerOn)
	{
		if(currentVolume<maxVolume)
		{
			currentVolume++;
			System.out.println("increase volume:"+currentVolume);
		}else
		{
			System.out.println("reached maximum volume:");
		}
	}
		else
		{
			System.out.println("the speaker is off");
		}	
}	
static void decreaseVolume()
{
	if(powerOn)
	{
		if(currentVolume<minVolume)
		{
			currentVolume--;
			System.out.println("decreaseVolume:"+currentVolume);
		}
		else
		{
			System.out.println("reached maximum volume");
		}
	}
	else
	{
		System.out.println("the Speaker is Off");
	}
}
}
		
	