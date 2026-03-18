public class WeChatExecutor
{
    public static void main(String[] args)
    {
        WeChat.sendMoments("My new photo");
        WeChat.sendMoments("Vacation", 300);
    }
}