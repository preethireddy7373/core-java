public class MojUserExecutor
{
    public static void main(String[] args)
    {
        MojUser.logIn("user@gmail.com", "pass123");
        MojUser.logIn(9876543210L, "pass456");
    }
}