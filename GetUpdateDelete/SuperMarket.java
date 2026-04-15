class SuperMarket
{
	String ProductNames[] = new String[8];
	int index;
	
	public boolean addProductNames(String productName)
	{
		boolean isAddedProductNames = false;
		if(productName != null && !productName.isEmpty())
		{
			ProductNames[index++] = productName;
			isAddedProductNames = true;
		}
		else
			System.out.println(productName +"is not valid");
		return isAddedProductNames;
	}
	
	public void getProductNames()
	{
		System.out.println("Super Market Product Names are...");
		for(String names : ProductNames)
		System.out.println(names);
	}
	
	public String getProductByName(String productName)
	{
		String name=null;
		for(String product:ProductNames)
		{
			if(product==productName)
			{
				name=product;
				break;
			}
		}
		if(name==null)
			System.out.println(productName+" not found");
		
		return name;
	}
	
	
	public boolean updateProduct(String existingProduct,String updatedProduct)
	{
		boolean isUpdated=false;
		
		for(int index=0;index<ProductNames.length;index++)
		{
			if(ProductNames[index]==existingProduct)
			{
				ProductNames[index]=updatedProduct;
				isUpdated=true;
			}
		}
		
		if(isUpdated==false)
			System.out.println(existingProduct+" is not found");
		
		return isUpdated;
	}
	
	
	public boolean deleteProduct(String deleteProduct)
	{
		boolean isDeleted=false;
		
		for(int index=0;index<ProductNames.length;index++)
		{
			if(ProductNames[index]==deleteProduct)
			{
				ProductNames[index]=null;
				isDeleted=true;
			}
		}
		
		if(isDeleted==false)
			System.out.println(deleteProduct+" not found");
		
		return isDeleted;
	}
}