class PoliceStationExecutor 
{
    public static void main(String[] args) 
	{

        PoliceStation ref = new PoliceStation();

		boolean added =  ref.addCase("Theft");
        ref.addCase("Robbery");
        ref.addCase("Murder");
        ref.addCase("Kidnapping");
        ref.addCase("Fraud");
        ref.addCase("Cyber Crime");
        ref.addCase("Assault");
        ref.addCase("Burglary");
        ref.addCase("Drug Case");
        ref.addCase("Traffic Violation");
        ref.addCase("Domestic Violence");
        ref.addCase("Harassment");
        ref.addCase("Smuggling");
        ref.addCase("Arson");
        ref.addCase("Extortion");
        ref.addCase("Forgery");

        ref.getCases();
    }
}