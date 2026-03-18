class Discord
{
    public static void joinServer(String serverName)
    {
        System.out.println("Joined server: " + serverName);
    }

    public static void joinServer(String serverName, String inviteCode)
    {
        System.out.println("Joined server: " + serverName);
        System.out.println("Invite Code: " + inviteCode);
    }
}