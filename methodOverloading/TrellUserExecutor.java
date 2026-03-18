public class TrellUserExecutor
{
    public static void main(String[] args)
    {
        TrellUser.logIn("user@gmail.com", "pass123");
        TrellUser.logIn(9876543210L, "pass456");
    }
}