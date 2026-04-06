class YouTubeExecutor 
{

    public static void main(String[] args)
	{

        YouTube ref = new YouTube();

        boolean added = ref.addVideoTitle("Java Tutorial");
        System.out.println(added);

        added = ref.addVideoTitle("Python Basics");
        System.out.println(added);

        added = ref.addVideoTitle("Spring Boot Guide");
        System.out.println(added);

        added = ref.addVideoTitle("React Crash Course");
        System.out.println(added);

        added = ref.addVideoTitle("HTML & CSS");
        System.out.println(added);

        added = ref.addVideoTitle("JavaScript Tutorial");
        System.out.println(added);

        added = ref.addVideoTitle("Data Structures");
        System.out.println(added);

        added = ref.addVideoTitle("Algorithms Explained");
        System.out.println(added);

        added = ref.addVideoTitle("System Design");
        System.out.println(added);

        added = ref.addVideoTitle("Microservices");
        System.out.println(added);

        added = ref.addVideoTitle("Docker Tutorial");
        System.out.println(added);

        added = ref.addVideoTitle("Kubernetes Basics");
        System.out.println(added);

        added = ref.addVideoTitle("AWS Introduction");
        System.out.println(added);

        added = ref.addVideoTitle("Machine Learning");
        System.out.println(added);

        added = ref.addVideoTitle("AI Concepts");
        System.out.println(added);

        ref.getAddVideoTitles();
    }
}