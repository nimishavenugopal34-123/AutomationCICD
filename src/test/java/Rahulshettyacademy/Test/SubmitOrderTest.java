package Rahulshettyacademy.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Rahulshetty.TestComponents.BaseTest;
import Rahulshettyacademy.PageObject.CartPage;
import Rahulshettyacademy.PageObject.CheckoutPage;
import Rahulshettyacademy.PageObject.ConfirmationPage;
import Rahulshettyacademy.PageObject.LandingPage;
import Rahulshettyacademy.PageObject.OrderPage;
import Rahulshettyacademy.PageObject.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	
	String productName = "ZARA COAT 3";

	@Test(dataProvider= "getData", groups= {"Purchase"})
	public void SubmitOrder(HashMap<String,String> input) throws IOException {
		
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();

		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckOut();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String ConfirMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(ConfirMessage.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dependsOnMethods = { "SubmitOrder" })
	public void OrderHistoryTest()

	{
		ProductCatalogue productCatalogue = landingPage.loginApplication("nim@gmail.com", "Nim@1234");
		OrderPage orderPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
		
		
	}
	

	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+ "//src//test//java//Rahulshetty//Data//PurchaseOrder.json");
		
		return new Object[][] {{data.get(0)}, {data.get(1)}};
		
	}
}



//@DataProvider
	//public Object[][] getData()
	//{
		//return new Object[][] {{"nim@gmail.com","Nim@1234","ZARA COAT 3" },{"saj@gmail.com","Saj@1234", "ADIDAS ORIGINAL" }};
	//}

//@DataProvider
	//public Object[][] getData()
	//{
//HashMap<String,String> map = new HashMap<String, String>();
//map.put("email", "nim@gmail.com");
//map.put("password", "Nim@1234");
//map.put("product", "ZARA COAT 3" );

//HashMap<Object,Object> map1 = new HashMap<Object, Object>();
//map.put("email", "saj@gmail.com");
//map.put("password", "Saj@1234");
//map.put("product", "ADIDAS ORIGINAL");
//return new Object[][] {{map}, {map1}};
