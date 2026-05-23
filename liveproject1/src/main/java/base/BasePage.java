package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class BasePage {

	private String url;
	private Properties properties;
	public static String screenshotDestinationPath;
	
	public BasePage() throws IOException {
		
		properties = new Properties();
		FileInputStream fileInputStream = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\main\\java\\resources\\config.properties");
		properties.load(fileInputStream);
	}
	
	public static WebDriver getDriver() throws IOException {
		
		return WebDriverInstance.getDriver();
	}
	
	public String getUrl() throws IOException {
		
		url = properties.getProperty("url");
		
		return url;
	}
	
	public String getEmail() throws IOException {
		
		return properties.getProperty("email");
	
	}
	
	public String getPassword() throws IOException {
		
		return properties.getProperty("password");
	}
	
	public static String takeSnapshot(String _name) throws IOException {
		File srcFile = ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.FILE);
	
		
		String destFile = System.getProperty("user.dir") + "\\target\\screenshots\\" + _name + timestamp() + ".png";
		screenshotDestinationPath = destFile;
		
		try {
			FileUtils.copyFile(srcFile, new File(destFile));
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return _name;
	}
	
	public static String timestamp() {
		return new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
	}
	
	public static String getScreenshotDestinationPath() {
		return screenshotDestinationPath;
	}
	
	public static void waitForElementInvisible(WebElement element, int timer) throws IOException {
		WebDriverWait wait = new WebDriverWait(getDriver(), timer);
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
}
