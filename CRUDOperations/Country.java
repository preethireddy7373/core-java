class Country 
{
    String states[] = new String[29];
    int index;

    public boolean addState(String state)
	{
        boolean isStateAdded = false;

        if (index < states.length) 
		{
            if (state != null && !state.isEmpty())
			{
                states[index++] = state;
                isStateAdded = true;
            } else
                System.out.println(state + " is not valid");
		}else System.out.println("this state is not avaliable");
            return isStateAdded;
        
    }

    public void getStates()
	{
        System.out.println("States list are:");
        for (String state : states)
            System.out.println(state);
    }
}