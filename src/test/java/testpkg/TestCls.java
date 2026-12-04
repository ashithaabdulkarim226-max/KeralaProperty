package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseCls;
import pagepkg.PageCls;

public class TestCls extends BaseCls {
   
	@Test
	public void loginTo()
	{
		PageCls ob=new PageCls(driver);
		ob.setValues("ashithaabdulkarim226@gmail.com", "madouk@553322");
		ob.login();
		
		
		
	}
}
