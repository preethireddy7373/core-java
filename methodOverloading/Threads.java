class Threads
{
    public static void postThread(String text)
    {
        System.out.println("Thread: " + text);
    }

    public static void postThread(String text, int replies)
    {
        System.out.println("Thread: " + text);
        System.out.println("Replies: " + replies);
    }
}