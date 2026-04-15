class IplExecutor
{
	public static void main(String[] args)
	{
		String rr[]={"won","won","won","won","no"};
		String pbks[]={"won","won","draw","won","not played"};
		String rcb[]={"won","won","loss","won","not played"};
		String srh[]={"loss","won","loss","loss","won"};
		String dc[]={"won","won","loss","loss","not played"};
		String gt[]={"loss","loss","won","won","not played"};
		String lsg[]={"loss","won","won","loss","not played"};
		String mi[]={"won","loss","loss","loss","not played"};
		String csk[]={"loss","loss","loss","won","not played"};
		String kkr[]={"loss","loss","draw","loss","not played"};
		Team teamOne=new Team();
		teamOne.name="RR";
		teamOne.Played=5;
		teamOne.won=4;
		teamOne.lost=1;
		teamOne.nrr=0.889;
		teamOne.points=8;
		teamOne.last5=rr;
		
		Team teamTwo=new Team();
		teamTwo.name="PBKS";
		teamTwo.Played=4;
		teamTwo.won=3;
		teamTwo.lost=0;
		teamTwo.nrr=0.720;
		teamTwo.points=7;
		teamTwo.last5=pbks;
	
		Team teamThree=new Team();
		teamThree.name="RCB";
		teamThree.Played=4;
		teamThree.won=3;
		teamThree.lost=1;
		teamThree.nrr=1.148;
		teamThree.points=6;
		teamThree.last5=rcb;
		
		Team teamFour=new Team();
		teamFour.name="SRH";
		teamFour.Played=5;
		teamFour.won=2;
		teamFour.lost=3;
		teamFour.nrr=0.576;
		teamFour.points=4;
		teamFour.last5=srh;
		
		Team teamFive=new Team();
		teamFive.name="DC";
		teamFive.Played=4;
		teamFive.won=2;
		teamFive.lost=2;
		teamFive.nrr=0.322;
		teamFive.points=4;
		teamFive.last5=dc;
		
		Team teamSix=new Team();
		teamSix.name="GT";
		teamSix.Played=4;
		teamSix.won=2;
		teamSix.lost=2;
		teamSix.nrr=0.029;
		teamSix.points=4;
		teamSix.last5=gt;
		
		Team teamSeven=new Team();
		teamSeven.name="LSG";
		teamSeven.Played=4;
		teamSeven.won=2;
		teamSeven.lost=2;
		teamSeven.nrr=0.427;
		teamSeven.points=4;
		teamSeven.last5=lsg;
		
		Team teamEight=new Team();
		teamEight.name="MI";
		teamEight.Played=4;
		teamEight.won=1;
		teamEight.lost=3;
		teamEight.nrr=0.772;
		teamEight.points=2;
		teamEight.last5=mi;
		
		Team teamNine=new Team();
		teamNine.name="CSK";
		teamNine.Played=4;
		teamNine.won=1;
		teamNine.lost=3;
		teamNine.nrr=1.532;
		teamNine.points=2;
		teamNine.last5=csk;
		
		Team teamTen=new Team();
		teamTen.name="KKR";
		teamTen.Played=4;
		teamTen.won=0;
		teamTen.lost=3;
		teamTen.nrr=1.315;
		teamTen.points=1;
		teamTen.last5=kkr;
		
		Team teams[]=new Team[10];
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
		
		Table table =new Table();
		table.teams = teams;
		
		Season season=new Season();
		season.table = table;
			
		Ipl ipl=new Ipl();
		
		ipl.season = season;
		 
		ipl.getIplDetails();	
	}
}