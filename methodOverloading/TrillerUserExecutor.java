public class TrillerUserExecutor
{
    public static void main(String[] args)
    {
        TrillerUser.logIn("user@gmail.com", "pass123");
        TrillerUser.logIn(9876543210L, "pass456");
    }
}