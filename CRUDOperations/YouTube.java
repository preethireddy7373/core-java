class YouTube
{
    String videoTitleNames[] = new String[15];
    int index;

    public boolean addVideoTitle(String videoTitle) {
        boolean isVideoAdded = false;

        if (index < videoTitleNames.length) {
            if (videoTitle != null && !videoTitle.isEmpty()) {

                videoTitleNames[index++] = videoTitle;
                isVideoAdded = true;

            } else {
                System.out.println(videoTitle + " is not valid");
            }
        } else {
            System.out.println("Video list is full");
        }

        return isVideoAdded;
    }

    public void getAddVideoTitles() {
        for (String videoTitle : videoTitleNames)
            System.out.println(videoTitle);
    }
}