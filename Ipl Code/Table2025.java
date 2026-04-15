class Table2025
{
	Team2025 teams[];
	
	public void getTableDetails()
	{
		for(Team2025 team : teams)
		{
			System.out.println("-----IPL 2025 Details-----");
			System.out.println("Name of the team: "+team.name);
            System.out.println("Number of matches played: "+team.playedMatches);
            System.out.println("Won Matches: "+team.won);
            System.out.println("Lost Matches: "+team.loss);
            System.out.println("Team Net Run Rate: "+team.nrr);
            System.out.println("Team points: "+team.points);
            
            System.out.print("Last matches: ");
            for(String s : team.last)
            {
                System.out.print(s+" ");
            }
            System.out.println("\n");
		}
	}
}