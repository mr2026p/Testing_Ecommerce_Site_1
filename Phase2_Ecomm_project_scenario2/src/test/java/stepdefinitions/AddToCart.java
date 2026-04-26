package stepdefinitions;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;


public class AddToCart {
	
	private WebDriver driver;
	@Given("user is on Safari Browser and is able to access ecommerce webpage")
	public void userIsOnEcommHomePage() {
		WebDriverManager.safaridriver().setup();
		//WebDriverManager.chromedriver().setup();
		driver = new SafariDriver();
		//driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://localhost/ATE_PEP2_Testing_Using_TestNG");
		
	}
	
	@Given("user clicks on Add to Cart button")
	public void userClicksOnAddToCartButton() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='cart-area']/child::*")).click();
		
	}
	@Then("check if Checkout button is clickable or not")
	public void userClicksOnCheckoutButton() throws InterruptedException {
		Thread.sleep(3000);
		//driver.findElement(By.xpath("//a[@href='checkout.html']")).click();
		//WebElement e1 = driver.findElement(By.xpath("//div[@class='checkout-btn mt-100'/child::*"));
		WebElement e1 = driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div/a"));
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		js.executeScript("arguments[0].scrollIntoView(true);", e1);
		Thread.sleep(2000);
		e1.click();
			
		///html/body/div[2]/div[2]/div[2]/div/a
		
	}
	@Then("check if Checkout page is displayed or not")
	public void amIOnCheckoutPage() {
		String title = driver.getTitle();
		System.out.println(title);
	}
	
	@And("Enter the values to fill up the Billing address")
	public void userAddsBillingDetails() {
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[1]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[1]")).sendKeys("Rich");
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[2]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[2]")).sendKeys("Jones");
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[3]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[3]")).sendKeys("Simplilearn");
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[4]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[4]")).sendKeys("1135 Cherry St");
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[5]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[5]")).sendKeys("address2");
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[6]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[6]")).sendKeys("34567");
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[7]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[7]")).sendKeys("Athens");
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[8]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[8]")).sendKeys("Georgia");
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[9]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[9]")).sendKeys("2346789456");
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[10]")).clear();
		driver.findElement(By.xpath("(//div[@class='col-12 col-md-6'])[1]/descendant::input[10]")).sendKeys("rjones@gmail.com");
		
		
	}
	
	@Then("user clicks on the place order button")
	public void userClicksOnPlaceOrderButton() {
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/a")).click();
		
		
	}
	
//	@Then("order should be placed successfully")
	//code to verify order placement
//	public void verify_order() {
		
	//}
	
	

}
