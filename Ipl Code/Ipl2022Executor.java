class Ipl2022Executor
{
	public static void main(String[] args)
	{
		String gt[]={"Won","Won","Won","Loss","Won","Won","Loss","Won","Won","Loss","Won","Won","Loss","Won"};
		String rr[]={"Won","Won","Loss","Won","Loss","Won","Won","Loss","Won","Loss","Won","Won","Loss","Won"};
		String lsg[]={"Won","Loss","Won","Won","Loss","Won","Loss","Won","Loss","Won","Won","Loss","Won","Loss"};
		String rcb[]={"Loss","Won","Loss","Won","Won","Loss","Won","Loss","Won","Loss","Won","Won","Loss","Won"};
		String dc[]={"Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss"};
		String pbks[]={"Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Loss","Loss"};
		String kkr[]={"Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Loss","Loss","Loss"};
		String srh[]={"Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Loss","Loss","Loss","Loss","Loss"};
		String csk[]={"Loss","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Loss","Loss","Loss","Loss"};
		String mi[]={"Loss","Loss","Loss","Won","Loss","Won","Loss","Loss","Loss","Loss","Won","Loss","Loss","Loss"};

		Team2022 teamOne=new Team2022();
		teamOne.name="GT";
		teamOne.playedMatches=14;
		teamOne.won=10;
		teamOne.loss=4;
		teamOne.nrr=0.316;
		teamOne.points=20;
		teamOne.last=gt;

		Team2022 teamTwo=new Team2022();
		teamTwo.name="RR";
		teamTwo.playedMatches=14;
		teamTwo.won=9;
		teamTwo.loss=5;
		teamTwo.nrr=0.298;
		teamTwo.points=18;
		teamTwo.last=rr;

		Team2022 teamThree=new Team2022();
		teamThree.name="LSG";
		teamThree.playedMatches=14;
		teamThree.won=9;
		teamThree.loss=5;
		teamThree.nrr=0.251;
		teamThree.points=18;
		teamThree.last=lsg;

		Team2022 teamFour=new Team2022();
		teamFour.name="RCB";
		teamFour.playedMatches=14;
		teamFour.won=8;
		teamFour.loss=6;
		teamFour.nrr=-0.253;
		teamFour.points=16;
		teamFour.last=rcb;

		Team2022 teamFive=new Team2022();
		teamFive.name="DC";
		teamFive.playedMatches=14;
		teamFive.won=7;
		teamFive.loss=7;
		teamFive.nrr=0.204;
		teamFive.points=14;
		teamFive.last=dc;

		Team2022 teamSix=new Team2022();
		teamSix.name="PBKS";
		teamSix.playedMatches=14;
		teamSix.won=7;
		teamSix.loss=7;
		teamSix.nrr=0.126;
		teamSix.points=14;
		teamSix.last=pbks;

		Team2022 teamSeven=new Team2022();
		teamSeven.name="KKR";
		teamSeven.playedMatches=14;
		teamSeven.won=6;
		teamSeven.loss=8;
		teamSeven.nrr=0.146;
		teamSeven.points=12;
		teamSeven.last=kkr;

		Team2022 teamEight=new Team2022();
		teamEight.name="SRH";
		teamEight.playedMatches=14;
		teamEight.won=6;
		teamEight.loss=8;
		teamEight.nrr=-0.379;
		teamEight.points=12;
		teamEight.last=srh;

		Team2022 teamNine=new Team2022();
		teamNine.name="CSK";
		teamNine.playedMatches=14;
		teamNine.won=4;
		teamNine.loss=10;
		teamNine.nrr=-0.203;
		teamNine.points=8;
		teamNine.last=csk;

		Team2022 teamTen=new Team2022();
		teamTen.name="MI";
		teamTen.playedMatches=14;
		teamTen.won=4;
		teamTen.loss=10;
		teamTen.nrr=-0.506;
		teamTen.points=8;
		teamTen.last=mi;

		Team2022 teams[]=new Team2022[10];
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

		Table2022 table=new Table2022();
		table.teams=teams;

		Season2022 season=new Season2022();
		season.table=table;

		Ipl2022 ipl=new Ipl2022();
		ipl.season=season;

		ipl.getIplDetails();
	}
}