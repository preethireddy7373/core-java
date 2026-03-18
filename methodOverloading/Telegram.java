class Telegram
{
    public static void sendFile(String fileName)
    {
        System.out.println("File: " + fileName);
    }

    public static void sendFile(String fileName, String receiver)
    {
        System.out.println("File: " + fileName);
        System.out.println("Receiver: " + receiver);
    }
}