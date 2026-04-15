class Ipl2025Executor
{
	public static void main(String[] args)
	{
		String csk[]={"Won","won","won","Loss","won","won","Loss","won","won","Loss","won","won","won","won"};
		String mi[]={"won","Loss","won","won","Loss","won","won","Loss","won","won","Loss","won","Loss","won"};
		String rcb[]={"won","won","Loss","won","won","Loss","won","won","Loss","won","Loss","won","won","Loss"};
		String kkr[]={"Loss","won","won","Loss","won","won","Loss","won","Loss","won","won","Loss","won","Loss"};
		String srh[]={"won","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss"};
		String rr[]={"Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won"};
		String dc[]={"won","Loss","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won"};
		String lsg[]={"Loss","won","Loss","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss"};
		String gt[]={"Loss","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss"};
		String pbks[]={"Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won","Loss","won"};

		Team2025 teamOne=new Team2025();
		teamOne.name="CSK";
		teamOne.playedMatches=14;
		teamOne.won=11;
		teamOne.loss=3;
		teamOne.nrr=1.210;
		teamOne.points=22;
		teamOne.last=csk;

		Team2025 teamTwo=new Team2025();
		teamTwo.name="MI";
		teamTwo.playedMatches=14;
		teamTwo.won=9;
		teamTwo.loss=5;
		teamTwo.nrr=0.850;
		teamTwo.points=18;
		teamTwo.last=mi;

		Team2025 teamThree=new Team2025();
		teamThree.name="RCB";
		teamThree.playedMatches=14;
		teamThree.won=9;
		teamThree.loss=5;
		teamThree.nrr=0.620;
		teamThree.points=18;
		teamThree.last=rcb;

		Team2025 teamFour=new Team2025();
		teamFour.name="KKR";
		teamFour.playedMatches=14;
		teamFour.won=8;
		teamFour.loss=6;
		teamFour.nrr=0.300;
		teamFour.points=16;
		teamFour.last=kkr;

		Team2025 teamFive=new Team2025();
		teamFive.name="SRH";
		teamFive.playedMatches=14;
		teamFive.won=7;
		teamFive.loss=7;
		teamFive.nrr=0.120;
		teamFive.points=14;
		teamFive.last=srh;

		Team2025 teamSix=new Team2025();
		teamSix.name="RR";
		teamSix.playedMatches=14;
		teamSix.won=7;
		teamSix.loss=7;
		teamSix.nrr=0.050;
		teamSix.points=14;
		teamSix.last=rr;

		Team2025 teamSeven=new Team2025();
		teamSeven.name="DC";
		teamSeven.playedMatches=14;
		teamSeven.won=6;
		teamSeven.loss=8;
		teamSeven.nrr=-0.200;
		teamSeven.points=12;
		teamSeven.last=dc;

		Team2025 teamEight=new Team2025();
		teamEight.name="LSG";
		teamEight.playedMatches=14;
		teamEight.won=6;
		teamEight.loss=8;
		teamEight.nrr=-0.350;
		teamEight.points=12;
		teamEight.last=lsg;

		Team2025 teamNine=new Team2025();
		teamNine.name="GT";
		teamNine.playedMatches=14;
		teamNine.won=5;
		teamNine.loss=9;
		teamNine.nrr=-0.600;
		teamNine.points=10;
		teamNine.last=gt;

		Team2025 teamTen=new Team2025();
		teamTen.name="PBKS";
		teamTen.playedMatches=14;
		teamTen.won=4;
		teamTen.loss=10;
		teamTen.nrr=-0.900;
		teamTen.points=8;
		teamTen.last=pbks;

		Team2025 teams[]=new Team2025[10];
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

		Table2025 table=new Table2025();
		table.teams=teams;

		Season2025 season=new Season2025();
		season.table=table;

		Ipl2025 ipl=new Ipl2025();
		ipl.season=season;

		ipl.getIplDetails();
	}
}