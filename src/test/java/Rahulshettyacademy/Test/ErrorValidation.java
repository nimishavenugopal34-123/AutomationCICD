package Rahulshettyacademy.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import Rahulshetty.TestComponents.BaseTest;
import Rahulshettyacademy.PageObject.CartPage;
import Rahulshettyacademy.PageObject.CheckoutPage;
import Rahulshettyacademy.PageObject.ConfirmationPage;
import Rahulshettyacademy.PageObject.LandingPage;
import Rahulshettyacademy.PageObject.ProductCatalogue; 


public class ErrorValidation extends BaseTest {

	@Test(groups= {"ErrorHandling"}) //retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException {
		String productName = "ZARA COAT 3";
		landingPage.loginApplication("nim@gmail.com", "Nim@123");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

	}
	
	@Test
	public void ProductErrorValidation() throws IOException {
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("nim@gmail.com", "Nim@1234");

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();

		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 3");
		Assert.assertTrue(match);

}}