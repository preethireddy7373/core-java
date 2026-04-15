class Ipl2023Executor
{
	public static void main(String[] args)
	{
		String gt[]={"Won","Won","Loss","Won","Won","Loss","Won","Won","Loss","Won","Won","Loss","Won","Won"};
		String csk[]={"Won","Loss","Won","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Won","Won"};
		String lsg[]={"Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss"};
		String mi[]={"Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Won","Won"};
		String rr[]={"Won","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Loss"};
		String rcb[]={"Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won"};
		String kkr[]={"Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Loss"};
		String pbks[]={"Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Loss","Loss"};
		String dc[]={"Loss","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Loss","Loss"};
		String srh[]={"Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Won","Loss","Loss","Loss","Loss"};

		Team2023 teamOne=new Team2023();
		teamOne.name="GT";
		teamOne.playedMatches=14;
		teamOne.won=10;
		teamOne.loss=4;
		teamOne.nrr=0.809;
		teamOne.points=20;
		teamOne.last=gt;

		Team2023 teamTwo=new Team2023();
		teamTwo.name="CSK";
		teamTwo.playedMatches=14;
		teamTwo.won=8;
		teamTwo.loss=5;
		teamTwo.nrr=0.652;
		teamTwo.points=17;
		teamTwo.last=csk;

		Team2023 teamThree=new Team2023();
		teamThree.name="LSG";
		teamThree.playedMatches=14;
		teamThree.won=8;
		teamThree.loss=5;
		teamThree.nrr=0.284;
		teamThree.points=17;
		teamThree.last=lsg;

		Team2023 teamFour=new Team2023();
		teamFour.name="MI";
		teamFour.playedMatches=14;
		teamFour.won=8;
		teamFour.loss=6;
		teamFour.nrr=-0.044;
		teamFour.points=16;
		teamFour.last=mi;

		Team2023 teamFive=new Team2023();
		teamFive.name="RR";
		teamFive.playedMatches=14;
		teamFive.won=7;
		teamFive.loss=7;
		teamFive.nrr=0.148;
		teamFive.points=14;
		teamFive.last=rr;

		Team2023 teamSix=new Team2023();
		teamSix.name="RCB";
		teamSix.playedMatches=14;
		teamSix.won=7;
		teamSix.loss=7;
		teamSix.nrr=0.135;
		teamSix.points=14;
		teamSix.last=rcb;

		Team2023 teamSeven=new Team2023();
		teamSeven.name="KKR";
		teamSeven.playedMatches=14;
		teamSeven.won=6;
		teamSeven.loss=8;
		teamSeven.nrr=-0.239;
		teamSeven.points=12;
		teamSeven.last=kkr;

		Team2023 teamEight=new Team2023();
		teamEight.name="PBKS";
		teamEight.playedMatches=14;
		teamEight.won=6;
		teamEight.loss=8;
		teamEight.nrr=-0.304;
		teamEight.points=12;
		teamEight.last=pbks;

		Team2023 teamNine=new Team2023();
		teamNine.name="DC";
		teamNine.playedMatches=14;
		teamNine.won=5;
		teamNine.loss=9;
		teamNine.nrr=-0.808;
		teamNine.points=10;
		teamNine.last=dc;

		Team2023 teamTen=new Team2023();
		teamTen.name="SRH";
		teamTen.playedMatches=14;
		teamTen.won=4;
		teamTen.loss=10;
		teamTen.nrr=-0.590;
		teamTen.points=8;
		teamTen.last=srh;

		Team2023 teams[]=new Team2023[10];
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

		Table2023 table=new Table2023();
		table.teams=teams;

		Season2023 season=new Season2023();
		season.table=table;

		Ipl2023 ipl=new Ipl2023();
		ipl.season=season;

		ipl.getIplDetails();
	}
}