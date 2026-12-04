package testpkg;


import org.testng.annotations.Test;

import basepkg.BaseCls;
import basepkg.DataDriven;
import pagepkg.AddPrptyPage;
import pagepkg.PageCls;


public class AddPrptyTest extends BaseCls{
	
	@Test(dataProvider="propertyData",
	dataProviderClass=DataDriven.class)
	
	public void addpptyMthd(String label,String price,String bed,String bath,String address,String adtitle,String summary,String Filepath) throws InterruptedException
	{
		
		PageCls login=new PageCls(driver);
		login.setValues("ashithaabdulkarim226@gmail.com", "madouk@553322");
		login.login();
		
		AddPrptyPage ppty=new AddPrptyPage(driver);
		
		ppty.scrolToaddPpty();
		ppty.clickAddPpty();
		ppty.propertyType();
		ppty.listPln();
		ppty.enterLabl(label);
		ppty.selectCtgry();
		ppty.setPrice(price);
		ppty.setBedno(Integer.parseInt(bed));
		ppty.setBathno(Integer.parseInt(bath));
		ppty.selctDistrict();
		ppty.slctLocotion();
		ppty.setAddrs(address);
		ppty.setadTile(adtitle);
		System.out.println("Summary value:" +summary);
		ppty.enterSummary(summary);
		ppty.fileUpload(Filepath);
		ppty.submit();
		Thread.sleep(5000);
	}

}
