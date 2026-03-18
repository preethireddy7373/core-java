public class MastodonUserExecutor
{
    public static void main(String[] args)
    {
        MastodonUser.logIn("user@gmail.com", "pass123");
        MastodonUser.logIn(9876543210L, "pass456");
    }
}