class CourseExecutor
{
	public static void main(String[]exe)
	{
	Course names = new Course();
	
	boolean added = names.addTechnologyNames("OOPs");
	System.out.println(added);
	
	added = names.addTechnologyNames("Sevelets");
	System.out.println(added);
	
	added = names.addTechnologyNames("JSP");
	System.out.println(added);
	
	added = names.addTechnologyNames("EJB");
	System.out.println(added);
	
	added = names.addTechnologyNames("JPA");
	System.out.println(added);
	
	added = names.addTechnologyNames("JMS");
	System.out.println(added);
	
	added = names.addTechnologyNames("Spring Core");
	System.out.println(added);
	
	added = names.addTechnologyNames("Spring Boot");
	System.out.println(added);
	
	added = names.addTechnologyNames("Spring MVC");
	System.out.println(added);
	
	added = names.addTechnologyNames("Spring Security");
	System.out.println(added);
	
	added = names.addTechnologyNames("JSF");
	System.out.println(added);
	
	added = names.addTechnologyNames("Hibernate");
	System.out.println(added);
	
	added = names.addTechnologyNames("REST APIs");
	System.out.println(added);
	
	added = names.addTechnologyNames("Gradle");
	System.out.println(added);
	
	added = names.addTechnologyNames("JUnit");
	System.out.println(added);
	
	names.getTechnologyNames();
	}
}