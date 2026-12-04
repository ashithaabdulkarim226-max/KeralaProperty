package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddPrptyPage {
	
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement addPpty;
	
	@FindBy(id="proptype")
	WebElement pptyType;
	
	@FindBy(id="listtype")
    WebElement listPlan;
	
	@FindBy(id="proplabel")
	WebElement pptyLabel;
	
	@FindBy(id="propcategory")
	WebElement categoryDrop;
	
	@FindBy(id="propcost")
	WebElement expPrice;
	
	@FindBy(id="propbeds")
	WebElement bedNo;
	
	@FindBy(id="propbaths")
	WebElement bathNo;
	
	@FindBy(id="district")
	WebElement districtDrop;
	
	@FindBy(id="proplocation")
	WebElement locationDrop;
	
	@FindBy(id="propaddress")
	WebElement addressField;
	
	@FindBy(id="introlabel")
	WebElement adTile;
	
	@FindBy(css="iframe.wysihtml5-sandbox")
	WebElement summaryFrame;
	
	@FindBy(css="body.wysihtml5-editor")
	WebElement summary;
	
	@FindBy(id="userfile")
	WebElement chooseFile;
	
	@FindBy(id="sub_frmproperty")
	WebElement submitBtn;
	
	public AddPrptyPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void scrolToaddPpty()
	{
		Actions ob=new Actions(driver);
		ob.scrollToElement(addPpty);
	}
	
	public void clickAddPpty()
	{
		addPpty.click();
	}
	
	public void propertyType()
	{
		Select drop=new Select(pptyType);
		drop.selectByValue("sale");
	}
	public void listPln()
	{
		Select ob=new Select(listPlan);
		ob.selectByValue("regular");
	}
	public void enterLabl(String label)
	{
		pptyLabel.sendKeys(label);
	}
	public void selectCtgry()
	{
		Select of=new Select(categoryDrop);
		of.selectByVisibleText("Residential Land");
	}
	public void setPrice(String price)
	{
		expPrice.sendKeys(price);
	}
	public void setBedno(int bedNum)
	{
		bedNo.sendKeys(String.valueOf(bedNum));
	}
	public void setBathno(int bathNum)
	{
		bathNo.sendKeys(String.valueOf(bathNum));
	}
	public void selctDistrict()
	{
		Select oq=new Select(districtDrop);
		oq.selectByVisibleText("Ernakulam");
	}
	public void slctLocotion()
	{
		Select ot=new Select(locationDrop);
		ot.selectByVisibleText("Angamaly");
	}
	public void setAddrs(String address)
	{
		addressField.sendKeys(address);
	}
	public void setadTile(String adtile)
	{
		adTile.sendKeys(adtile);
	}
	public void enterSummary(String text)
	{
		driver.switchTo().frame(summaryFrame);
		WebElement summary=driver.findElement(By.cssSelector("body.wysihtml5-editor"));
		summary.clear();
		summary.sendKeys(text);
		driver.switchTo().defaultContent();
	}
	public void fileUpload(String filepath)
	{
		chooseFile.sendKeys(filepath);
	}
	public void submit()
	{
		submitBtn.click();
	}
}
