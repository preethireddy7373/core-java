public class TelegramExecutor
{
    public static void main(String[] args)
    {
        
        Telegram.sendFile("photo.jpg");
		
        Telegram.sendFile("document.pdf", "Rahul");
    }
}