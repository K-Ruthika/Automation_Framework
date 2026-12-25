package com.shoppersstack.generics;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

import com.shoppersstack.pages.HomePage;
import com.shoppersstack.pages.LoginPage;
import com.shoppersstack.pages.WelcomePage;

@Listeners(com.shoppersstack.generics.ListenerImplementation.class)
public class BaseClass {
	public static WebDriver driver;
	public static WelcomePage welcome;
	public static LoginPage loginPage;
	public static HomePage homePage;
	public static FileUtility futlis;
	public static UtilityClass utlis;
	
	public void initializePageClasses(WebDriver driver) {
		welcome = new WelcomePage(driver);
		loginPage = new LoginPage(driver);
		homePage = new HomePage(driver);
	}
	@BeforeTest
	public void openBrower() throws IOException {
		ChromeOptions opts = new ChromeOptions();
		opts.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(opts);
		initializePageClasses(driver);
		futlis = new FileUtility();
		utlis = new UtilityClass(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String url = futlis.getPropertyData("url");
		driver.get(url);
		welcome.setLoginLink();
		String email = futlis.getPropertyData("email");
		driver.get(email);
		String pwd = futlis.getPropertyData("password");
		driver.get(pwd);
		loginPage.setLogin(email, pwd);	
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
