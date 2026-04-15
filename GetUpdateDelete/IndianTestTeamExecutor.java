class IndianTestTeamExecutor
{
	public static void main(String[]exe)
	{
		IndianTestTeam players = new IndianTestTeam();
		
		boolean added = players.addPlayersNames("Shubman Gill");
		System.out.println(added);
		
		added = players.addPlayersNames("Rishab Pant");
		System.out.println(added);
		
		added = players.addPlayersNames("Yashasvi Jaiswal");
		System.out.println(added);
		
		added = players.addPlayersNames("KL Rahul");
		System.out.println(added);
		
		added = players.addPlayersNames("Sai Sudharsan");
		System.out.println(added);
		
		added = players.addPlayersNames("Karun Nair");
		System.out.println(added);
		
		added = players.addPlayersNames("Ravindra Jadeja");
		System.out.println(added);
		
		added = players.addPlayersNames("Washington Sundar");
		System.out.println(added);
		
		added = players.addPlayersNames("Jasprit Bumrah");
		System.out.println(added);
		
		added = players.addPlayersNames("Mohammed Siraj");
		System.out.println(added);
		
		added = players.addPlayersNames("Akash Deep");
		System.out.println(added);
			
		players.getPlayersNames();
		
		String player=ref.getPlayerByName("Virat");
		System.out.println(player+" is available");
		
		boolean updated=ref.updatePlayer("Rahul","KL Rahul");
		System.out.println(updated);
		
		ref.getPlayersNames();
		
		boolean deleted=ref.deletePlayer("Gill");
		System.out.println(deleted);
		
		ref.getPlayersNames();
	}
}