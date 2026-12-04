package basepkg;

import java.io.IOException;
import org.testng.annotations.DataProvider;

import utilpkg.UtilClass;

public class DataDriven {
	
	@DataProvider(name="propertyData")
	
	public Object[][] getData() throws IOException
	{
		String path="C:\\Users\\user\\Desktop\\software testing\\PropertyData.xlsx";
		return UtilClass.getTestData(path, "Sheet1");
	}
    
	
}
