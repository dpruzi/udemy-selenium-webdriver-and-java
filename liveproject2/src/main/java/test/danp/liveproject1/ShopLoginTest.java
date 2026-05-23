package test.danp.liveproject1;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Dictionary;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BasePage;
import base.ExtentManager;
import base.Hooks;
import pageObjects.Homepage;
import pageObjects.ShopContentPanel;
import pageObjects.ShopHomepage;
import pageObjects.ShopLoginPage;
import pageObjects.ShopProductPage;
import pageObjects.ShopYourAccount;
import pageObjects.ShoppingCart;

@Listeners(resources.Listeners.class)

public class ShopLoginTest extends Hooks {

	public ShopLoginTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@Test
	public void addRemoveItem() throws IOException, InterruptedException {
		
		ExtentManager.log("Starting ShopLoginTest...");
		
		// creating an object of the automationtesting.co.uk webpage
		Homepage home = new Homepage();
		
		home.getCookie().click();

		//handle cookie visibility using JSE - added 20230217
		//JavascriptExecutor jse = (JavascriptExecutor)getDriver();
		//jse.executeScript("arguments[0].scrollIntoView()", home.getTestStoreLink()); 
		home.getTestStoreLink().click();

		// creating an object of the test store homepage
		ShopHomepage shopHome = new ShopHomepage();
		shopHome.getLoginButton().click();

		FileInputStream workbookLocation = new FileInputStream(System.getProperty("user.dir") +
				"\\src\\main\\java\\resources\\credentials.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(workbookLocation);
		XSSFSheet sheet = workbook.getSheetAt(0);
		
		Row row1 = sheet.getRow(1);
		Cell cellR1C0 = row1.getCell(0);
		Cell cellR1C1 = row1.getCell(1);
		
		String emailRow1 = cellR1C0.toString();
		String passwordRow1 = cellR1C1.toString();
		
		HashMap<String, String> emailsAndPasswords = new HashMap<String, String>();
		
		//Populate emails and passwords
		Boolean hasFoundEmptyCell = false;
		//Start at row 1
		int checkingRowIndex = 1;
		while (hasFoundEmptyCell == false) {
			//First check if the Row we're checking is null
			if (sheet.getRow(checkingRowIndex) == null) {
				break;
			}
			
			Row checkingRow = sheet.getRow(checkingRowIndex);
			
			String emailToAdd = checkingRow.getCell(0).toString();
			String passwordToAdd = checkingRow.getCell(1).toString();
			
			System.out.println("emailToAdd: " + emailToAdd);
			System.out.println("passwordToAdd: " + passwordToAdd);
			
			if (emailToAdd == "") {
				hasFoundEmptyCell = true;
			}
			else {
				emailsAndPasswords.put(emailToAdd, passwordToAdd);
				
				checkingRowIndex++;
			}
		}
		
		ShopLoginPage shop = new ShopLoginPage();

		//for (String key : emailsAndPasswords.keySet()) {
		for (Map.Entry<String, String> entry : emailsAndPasswords.entrySet()) {
			String key = entry.getKey();
			String value = entry.getValue();
			
			System.out.println("Trying email: " + key);
			System.out.println("Trying password: " + emailsAndPasswords.get(key));
			
			shop.getEmail().sendKeys(key);
			shop.getPassword().sendKeys(value);
			shop.getSubmitBtn().click();
			Thread.sleep(2000);
			
			ShopYourAccount yourAcc = new ShopYourAccount();
			
			try {
				yourAcc.getSignOutBtn().click();
				ExtentManager.pass("User HAS signed in");
			} catch (Exception e) {
				ExtentManager.fail("User could NOT sign in");
			}
			
			Thread.sleep(2000);
		}
	}

}