class ShareChat
{
    public static void uploadPost(String text)
    {
        System.out.println("Post: " + text);
    }

    public static void uploadPost(String text, int likes)
    {
        System.out.println("Post: " + text);
        System.out.println("Likes: " + likes);
    }
}