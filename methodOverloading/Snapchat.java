class Snapchat
{
    public static void sendSnap(String name)
    {
        System.out.println("Snap sent to " + name);
    }

    public static void sendSnap(String name, String filter)
    {
        System.out.println("Snap sent to " + name);
        System.out.println("Filter used: " + filter);
    }
}