public class SignalUserExecutor
{
    public static void main(String[] args)
    {
        SignalUser.logIn("user@gmail.com", "pass123");
        SignalUser.logIn(9876543210L, "pass456");
    }
}