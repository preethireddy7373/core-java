class Petroleum 
{
    String featureNames[] = new String[10];
    int index;

    public boolean addFeature(String feature) 
	{
        if (feature != null && !feature.isEmpty())
			{
            if (index < featureNames.length)
				{
                featureNames[index++] = feature;
                return true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(feature + " is invalid");
        }
        return false;
    }

    public void getFeatures()
	{
        System.out.println("Petroleum Features:");
        for (String f : featureNames)
			{
            if (f != null) {
                System.out.println(f);
            }
        }
    }

    public String getFeatureByName(String name) 
	{
        for (String f : featureNames) 
		{
            if (f != null && f.equals(name)) 
			{
                return f;
            }
        }
        System.out.println(name + " is not found");
        return null;
    }

    public boolean updateFeature(String oldName, String newName)
	{
        for (int i = 0; i < featureNames.length; i++) 
		{
            if (featureNames[i] != null && featureNames[i].equals(oldName))
				{
                featureNames[i] = newName;
                return true;
            }
        }
        System.out.println(oldName + " is not found");
        return false;
    }

    public boolean deleteFeature(String name)
	{
        for (int i = 0; i < featureNames.length; i++) 
		{
            if (featureNames[i] != null && featureNames[i].equals(name))
				{

                
                for (int j = i; j < featureNames.length - 1; j++) 
				{
                    featureNames[j] = featureNames[j + 1];
                }
                featureNames[featureNames.length - 1] = null;

                return true;
            }
        }
        System.out.println(name + " is not found");
        return false;
    }
}