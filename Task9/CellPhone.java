class CellPhone
{
    static int maxVolume = 10;
    static int minVolume = 0;
    static int currentVolume;

    static boolean powerOn;

    static void powerOn(boolean status)
    {
        powerOn = status;

        if(powerOn)
        {
            System.out.println("The cellphone power is On");
        }
        else
        {
            System.out.println("The cellphone power is Off");
        }
    }

    static void increaseVolume()
    {
        if(powerOn)
        {
            if(currentVolume < maxVolume)
            {
                currentVolume++;
                System.out.println("Volume increased to: " + currentVolume);
            }
            else
            {
                System.out.println("Maximum volume reached");
            }
        }
        else
        {
            System.out.println("The cellphone is Off");
        }
    }

    static void decreaseVolume()
    {
        if(powerOn)
        {
            if(currentVolume > minVolume)
            {
                currentVolume--;
                System.out.println("Volume decreased to: " + currentVolume);
            }
            else
            {
                System.out.println("Minimum volume reached");
            }
        }
        else
        {
            System.out.println("The cellphone is Off");
        }
    }
}

