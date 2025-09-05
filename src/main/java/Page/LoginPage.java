package Page;

import java.awt.Window;
import java.security.PublicKey;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;
	/*-----------------------Clicking Element Tab--------------------*/
	private By Element = By.xpath("//*[@id=\"app\"]/div/div/div[2]/div/div[1]");
	public void EleClick() {
		driver.findElement(Element).click();
	}
	/*------------------------------Text Field Window----------------------*/
	
	private By Text = By.id("item-0");
	
	/*-------------------------------------------------------------*/
	private By fullNameField = By.id("userName");
	private By Emailbox = By.id("userEmail");
	private By currentAdd = By.id("currentAddress");
	private By permanentAdd = By.id("permanentAddress");
	private By submitBtn = By.xpath("//button[@id='submit']");
	/*-------------------------------------------------------------*/
	//Constructor
	public LoginPage(WebDriver driver) {
		this.driver =driver;
	}
	//Calling Elements
	public void Enterfullname(String Fullname) {
		
		driver.findElement(fullNameField).clear();
		driver.findElement(fullNameField).sendKeys(Fullname);
	}
	public void EnterEmail(String Email) {
		driver.findElement(Emailbox).clear();
		driver.findElement(Emailbox).sendKeys(Email);
	}
	public void EnterCrtAdd(String CrtAdd) {
		driver.findElement(currentAdd).clear();
		driver.findElement(currentAdd).sendKeys(CrtAdd);
	}
	public void EnterPerAdd(String PerAdd) {
		driver.findElement(permanentAdd).clear();
		driver.findElement(permanentAdd).sendKeys(PerAdd);
	}
	public void ClickFun() {
		
		driver.findElement(submitBtn).click();
	}
	/*------------------------------------------------------------------*/
	/*-----------------------Click text Field Tab----------------------*/
	public void textClick() {
		driver.findElement(Text).click();
	}
	
	/*--------------------------------------------------------------------*/
	/*------------------------Check Box Window--------------------------------------------*/
	private By checkbox = By.id("item-1");
	//Clicking Toggles
	private By TogglePrimary = By.xpath("//div[@id='tree-node']/ol[1]/li[1]/span/button[1]");
	private By ToggleDesktop = By.xpath("//div[@id='tree-node']/ol[1]//ol[1]/li[1]/span/button[1]");
	private By ToggleDocument = By.xpath("//div[@id='tree-node']/ol[1]//ol[1]/li[2]/span/button[1]");
		private By togglewrkspace = By.xpath("//div[@id='tree-node']/ol[1]//ol[1]//ol[1]/li[1]/span/button[1]");
		private By toggleoffice = By.xpath("//div[@id='tree-node']/ol[1]//ol[1]//ol[1]/li[2]/span/button[1]");
	private By ToggleDownloads = By.xpath("//div[@id='tree-node']/ol[1]//ol[1]/li[3]/span/button[1]");
	//clicking boxes
	private By tickHome = By.xpath("//div[@id='tree-node']/ol[1]/li[1]/span/label/span[1]");
	private By tickDesktop = By.xpath("//div[@id='tree-node']/ol[1]//ol[1]/li[1]/span[1]/label[@for='tree-node-desktop']");
	private By tickDocument = By.xpath("//div[@id='tree-node']/ol[1]//ol[1]/li[2]/span[1]/label[@for='tree-node-documents']");
		private By tickworkspc =By.xpath("//div[@id='tree-node']/ol[1]//ol[1]//ol[1]/li[1]/span[1]/label/span[1]");
		private By tickoffice =By.xpath("//div[@id='tree-node']/ol[1]//ol[1]//ol[1]/li[2]/span[1]/label/span[1]");
	private By tickDownload =By.xpath("//div[@id='tree-node']/ol[1]//ol[1]/li[3]/span[1]/label[@for='tree-node-downloads']");
	 
	/*------------------------------------------------------------------*/
	
		
	//Calling Elements
	public void Toggles() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(TogglePrimary).click();
		driver.findElement(ToggleDesktop).click();
		driver.findElement(ToggleDocument).click();
		driver.findElement(togglewrkspace).click();
		driver.findElement(toggleoffice).click();
		driver.findElement(ToggleDownloads).click();
	}
	public void tickbox() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(tickHome).click();
		driver.findElement(tickDesktop).click();
		driver.findElement(tickDocument).click();
		driver.findElement(tickworkspc).click();
		driver.findElement(tickoffice).click();
		driver.findElement(tickDownload).click();
	}
	/*-------------------------Click Check box Tab----------------------*/
	public void Clickchckbox() {
		driver.findElement(checkbox).click();
	}
	/*----------------------------Radio button Tab-----------------------*/
	private By radbtn = By.id("item-2");
	/*-----------------Clicking Radio atb---------*/
	public void RadioButton() {
		driver.findElement(radbtn).click();
	}
	//Calling Elements
	private By yesbtn = By.id("yesRadio");
	
	public void radioTab() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
		
		driver.findElement(yesbtn).click();
	}
	
	
}
