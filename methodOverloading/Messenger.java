class Messenger
{
    public static void sendChat(String name)
    {
        System.out.println("Chat sent to " + name);
    }

    public static void sendChat(String name, String message)
    {
        System.out.println("Chat sent to " + name);
        System.out.println("Message: " + message);
    }
}