package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageCls {
	
	WebDriver driver;
	
	@FindBy(id="ulogin")
	WebElement username;
	
	@FindBy(id="upass")
	WebElement password;
	
	@FindBy(id="sub_logbtn")
	WebElement loginBtn;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement addPrpty;
	
	public PageCls(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String usrnm,String pass)
	{
		username.sendKeys(usrnm);
		password.sendKeys(pass);
	}
	
	public void login()
	{
		loginBtn.click();
	}
	

	
	
}
