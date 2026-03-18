public class ParlerUserExecutor
{
    public static void main(String[] args)
    {
        ParlerUser.logIn("user@gmail.com", "pass123");
        ParlerUser.logIn(9876543210L, "pass456");
    }
}