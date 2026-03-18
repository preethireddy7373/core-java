public class RoposoUserExecutor
{
    public static void main(String[] args)
    {
        RoposoUser.logIn("user@gmail.com", "pass123");
        RoposoUser.logIn(9876543210L, "pass456");
    }
}