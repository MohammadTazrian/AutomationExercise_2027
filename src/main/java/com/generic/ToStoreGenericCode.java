package com.generic;

import org.openqa.selenium.WebDriver;

import com.pagefactory.MasterPageFactory;
import com.util.ConfigReader;
import com.util.Highlighter;
import com.util.Screenshot;

public class ToStoreGenericCode {

	
	
//	WebDriver driver;
//	MasterPageFactory mpf;
//	public void getLogin() {
//		
//		//WebDriverManager.chromedriver().setup();
//		//driver = new ChromeDriver();
//		//driver.manage().window().maximize();
//		
//		DriverManager dm = new DriverManager();
//		driver = dm.getDriver(driver, ConfigReader.getConfigValue("Browser"));
//		
//		
//		driver.navigate().to(ConfigReader.getConfigValue("URL"));
//	
//		mpf = new MasterPageFactory(driver);
//		
//		mpf.getMainPageLoginBtn().click();
//		//driver.findElement(By.xpath("//*[@class='fa fa-lock']")).click();
//		
//		Highlighter.addColor(driver, mpf.getEmail());
//		mpf.getEmail().sendKeys(ConfigReader.getConfigValue("Email"));
//		Highlighter.addColor(driver, mpf.getPassword());
//		mpf.getPassword().sendKeys(ConfigReader.getConfigValue("Password"));
//		//driver.findElement(By.xpath("(//*[@type='email'])[1]")).sendKeys("jirusama111@gmail.com");
//		//driver.findElement(By.xpath("//*[@type='password']")).sendKeys("ps1295ps");
//		
//		mpf.getLoginBtn().click();
//		//driver.findElement(By.xpath("(//*[@type='submit'])[1]")).click();
//		
//		String textVerify = mpf.getLogoutBtn().getText();
//		//String textVerify = driver.findElement(By.xpath("//*[text() = ' Logout']")).getText();
//		
//		System.out.println(textVerify);
//		
//		Screenshot.getScreenShot(driver, "Login Page Picture");
//		
//		driver.quit();
//		
//	}
	
}
