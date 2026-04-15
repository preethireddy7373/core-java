class Table
{
	Team teams[]=new Team[10];
	
	public void getTableDetails()
	{ 
		for(Team team : teams)
		{
			System.out.println("The Points of each team:");
			System.out.println(team.name);	
			System.out.println(team.Played);
			System.out.println(team.won);
			System.out.println(team.lost);
			System.out.println(team.nrr);
			System.out.println(team.points);
			for(String last5: team.last5)
			{
			 System.out.println(last5);	
			}
			System.out.println("\n");
		}	
	 }
}