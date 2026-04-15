class Ipl2024Executor
{
	public static void main(String[] args)
	{
		String kkr[]={"Won","Won","Lost","Won","Won","Lost","Won","Won","Lost","Won","Won","Lost","Won","Won"};
		String srh[]={"Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Won"};
		String rr[]={"Won","Won","Won","Lost","Won","Won","Lost","Won","Won","Lost","Won","Won","Lost","Won"};
		String rcb[]={"Lost","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Won"};
		String csk[]={"Won","Lost","Won","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Lost"};
		String dc[]={"Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won"};
		String lsg[]={"Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost"};
		String gt[]={"Lost","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost"};
		String pbks[]={"Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won"};
		String mi[]={"Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Won","Lost","Lost"};

		Team2024 teamOne=new Team2024();
		teamOne.name="KKR";
		teamOne.playedMatches=14;
		teamOne.won=11;
		teamOne.lost=3;
		teamOne.nrr=1.428;
		teamOne.points=22;
		teamOne.last=kkr;

		Team2024 teamTwo=new Team2024();
		teamTwo.name="SRH";
		teamTwo.playedMatches=14;
		teamTwo.won=8;
		teamTwo.lost=5;
		teamTwo.nrr=0.414;
		teamTwo.points=17;
		teamTwo.last=srh;

		Team2024 teamThree=new Team2024();
		teamThree.name="RR";
		teamThree.playedMatches=14;
		teamThree.won=8;
		teamThree.lost=5;
		teamThree.nrr=0.273;
		teamThree.points=17;
		teamThree.last=rr;

		Team2024 teamFour=new Team2024();
		teamFour.name="RCB";
		teamFour.playedMatches=14;
		teamFour.won=7;
		teamFour.lost=7;
		teamFour.nrr=0.459;
		teamFour.points=14;
		teamFour.last=rcb;

		Team2024 teamFive=new Team2024();
		teamFive.name="CSK";
		teamFive.playedMatches=14;
		teamFive.won=7;
		teamFive.lost=7;
		teamFive.nrr=0.392;
		teamFive.points=14;
		teamFive.last=csk;

		Team2024 teamSix=new Team2024();
		teamSix.name="DC";
		teamSix.playedMatches=14;
		teamSix.won=7;
		teamSix.lost=7;
		teamSix.nrr=-0.377;
		teamSix.points=14;
		teamSix.last=dc;

		Team2024 teamSeven=new Team2024();
		teamSeven.name="LSG";
		teamSeven.playedMatches=14;
		teamSeven.won=7;
		teamSeven.lost=7;
		teamSeven.nrr=-0.667;
		teamSeven.points=14;
		teamSeven.last=lsg;

		Team2024 teamEight=new Team2024();
		teamEight.name="GT";
		teamEight.playedMatches=14;
		teamEight.won=5;
		teamEight.lost=7;
		teamEight.nrr=-1.063;
		teamEight.points=12;
		teamEight.last=gt;

		Team2024 teamNine=new Team2024();
		teamNine.name="PBKS";
		teamNine.playedMatches=14;
		teamNine.won=5;
		teamNine.lost=9;
		teamNine.nrr=-0.353;
		teamNine.points=10;
		teamNine.last=pbks;

		Team2024 teamTen=new Team2024();
		teamTen.name="MI";
		teamTen.playedMatches=14;
		teamTen.won=4;
		teamTen.lost=10;
		teamTen.nrr=-0.318;
		teamTen.points=8;
		teamTen.last=mi;

		Team2024 teams[]=new Team2024[10];
		teams[0]=teamOne;
		teams[1]=teamTwo;
		teams[2]=teamThree;
		teams[3]=teamFour;
		teams[4]=teamFive;
		teams[5]=teamSix;
		teams[6]=teamSeven;
		teams[7]=teamEight;
		teams[8]=teamNine;
		teams[9]=teamTen;

		Table2024 table=new Table2024();
		table.teams=teams;

		Season2024 season=new Season2024();
		season.table=table;

		Ipl2024 ipl=new Ipl2024();
		ipl.season=season;

		ipl.getIplDetails();
	}
}