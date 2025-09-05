package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Page.LoginPage;

public class LoginTest extends BaseTest{

		@Test
		public void testValidLogin() {
			
			LoginPage loginPage =new LoginPage(driver);
			
			loginPage.EleClick();
			loginPage.textClick();
			loginPage.Enterfullname("Rohan");
			loginPage.EnterEmail("ravinpbl2211@gmail.com");
			loginPage.EnterCrtAdd("Bangalore");
			loginPage.EnterPerAdd("Madurai");
			loginPage.ClickFun();
			
			
			System.out.println("Title of the Page: "+ driver.getTitle());
			Assert.assertEquals(driver.getTitle(), "Title");
		}
		
		@Test
		public void testCheckbox() {
			LoginPage checkbox = new LoginPage(driver);
			
			//checkbox.EleClick();
			checkbox.Clickchckbox();
			checkbox.Toggles();
			checkbox.tickbox();
		}
		
		@Test
		public void radiobtn() {
			LoginPage radio = new LoginPage(driver);
			
			//radio.EleClick();
			radio.RadioButton();
			radio.radioTab();
		}
}
