public class NextdoorUserExecutor
{
    public static void main(String[] args)
    {
        NextdoorUser.logIn("user@gmail.com", "pass123");
        NextdoorUser.logIn(9876543210L, "pass456");
    }
}