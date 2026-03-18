public class ThreadsExecutor
{
    public static void main(String[] args)
    {
        Threads.postThread("New discussion");
        Threads.postThread("Tech talk", 20);
    }
}