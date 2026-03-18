public class VKUserExecutor
{
    public static void main(String[] args)
    {
        VKUser.logIn("user@gmail.com", "pass123");
        VKUser.logIn(9876543210L, "pass456");
    }
}