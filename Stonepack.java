package Test;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class Stonepack 
{
	WebDriver driver;
	String Name = "Yogeshwaran_" + System.currentTimeMillis();
	@BeforeTest
	public void Launch()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.invoiceplane.com/");
	}
	@Test(priority =1 )
	public void Login() throws AWTException
	{
		//Login Credentials
		driver.findElement(By.id("email")).sendKeys("admin@invoiceplane.com");
		driver.findElement(By.id("password")).sendKeys("demopassword");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//Client Creation
		driver.findElement(By.xpath("//span[text()='Add Client']")).click();
		driver.findElement(By.id("client_name")).sendKeys(Name);
		driver.findElement(By.id("client_surname")).sendKeys("Singaravel");
		driver.findElement(By.id("client_company")).sendKeys("Zifo");
		driver.findElement(By.id("select2-client_language-container")).click();
		driver.findElement(By.xpath("(//input[@class=\"select2-search__field\"])[1]")).sendKeys("English");
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		//Address 
		driver.findElement(By.id("client_address_1")).sendKeys("370/55 - 10th Car Street,");
		driver.findElement(By.id("client_address_2")).sendKeys("Opposite to Om Sakthi Xerox");
		driver.findElement(By.id("client_city")).sendKeys("Chennai");
		driver.findElement(By.id("client_state")).sendKeys("Tamil Nadu");
		driver.findElement(By.id("client_zip")).sendKeys("600089");
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,600)");
		driver.findElement(By.xpath("(//span[@class='select2-selection__arrow'])[2]")).click();
		driver.findElement(By.xpath("//input[@class='select2-search__field']")).sendKeys("India");
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		//Contact Information
		driver.findElement(By.id("client_phone")).sendKeys("9876543210");
		driver.findElement(By.id("client_mobile")).sendKeys("8523697400");
		driver.findElement(By.id("client_email")).sendKeys("stonepack123@gmail.com");
		js.executeScript("window.scrollBy(0,-600)");
		
		//Save Button
		driver.findElement(By.id("btn-submit")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Success Message Validation
		WebElement Client_Result = driver.findElement(By.xpath("//span[text()='Record successfully created']"));
		String actual = Client_Result.getText();
		System.out.println(actual);	
		String expected = "Record successfully created";
		Assert.assertEquals(actual,expected);
		
		//Client appears in client list
		driver.findElement(By.xpath("//span[text()='Clients']")).click();
		driver.findElement(By.xpath("//a[text()='View Clients']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("filter")));
		search.sendKeys(Name);
		
		
	}
	@Test(priority = 2)
	public void InvoiceCreation() throws AWTException
	{
		//Invoice Creation
		driver.findElement(By.xpath("//a[.//span[text()='Invoices']]")).click();
		driver.findElement(By.xpath("//*[@id=\"main-area\"]/div[1]/ul/li[3]/a/i")).click();
		driver.findElement(By.xpath("//*[@id=\"headerbar\"]/div[1]/a/i")).click();
		//Clicking the Client field
		driver.findElement(By.id("select2-create_invoice_client_id-container")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		//Waiting for presence of SearchBox 
		WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='select2-search__field']")));
		searchBox.sendKeys(Name);
		//Waiting for the matching client
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(@class,'select2-results__option') and contains(text(),'" + Name + "')]"))).click();
		driver.findElement(By.id("invoice_password")).sendKeys("TN48@1511");
		driver.findElement(By.id("invoice_create_confirm")).click();
		
		//Declaration and Initialization for the First product
		String product="Shirt";
		int qty = 2;
		int price = 3000;
		int discountPerItem=200;
		int discount = 200;
		double taxPercent = 19.0;
		
		// Details of First Product
		driver.findElement(By.xpath("(//input[@id=\"item_name\"])[2]")).sendKeys(product);
		driver.findElement(By.xpath("(//input[@id='item_quantity'])[2]")).sendKeys(String.valueOf(qty));
		driver.findElement(By.xpath("(//input[@id='item_price'])[2]")).sendKeys(String.valueOf(price));
		driver.findElement(By.xpath("(//input[@id='item_discount_amount_'])[2]")).sendKeys(String.valueOf(discount));
		WebElement Tax = driver.findElement(By.xpath("(//select[@id='item_tax_rate_id'])[2]"));
		Select se= new Select(Tax);
		se.selectByIndex(9);
		
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300)");
		driver.findElement(By.xpath("//*[@id=\"invoice_form\"]/div/div[3]/div[1]/div/a[1]")).click();
		
		//Declaration and Initialization for the Second product
		String product2="Shirt";
		int qty2 = 2;
		int price2 = 5000;
		int discountPerItem2=200;
		int discount2 = 200;
		int taxPercent2 = 19;

		// Details of Second Product
		driver.findElement(By.xpath("(//input[@id=\"item_name\"])[3]")).sendKeys(product2);
		driver.findElement(By.xpath("(//input[@id='item_quantity'])[3]")).sendKeys(String.valueOf(qty2));
		driver.findElement(By.xpath("(//input[@id='item_price'])[3]")).sendKeys(String.valueOf(price2));
		driver.findElement(By.xpath("(//input[@id='item_discount_amount_'])[3]")).sendKeys(String.valueOf(discount2));
		WebElement Tax1 = driver.findElement(By.xpath("(//select[@id='item_tax_rate_id'])[3]"));
		Select se1= new Select(Tax1);
		se1.selectByIndex(9);

		JavascriptExecutor jse =(JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,-300)");
		driver.findElement(By.xpath("//a[@id='btn_save_invoice']")).click();
		System.out.println("Invoice Created Successfully");
		
		// Calculation for First product
	    double subtotal = qty * price;                  // 6000
	    double totalDiscount = qty * discountPerItem;   // 400
	    double taxableAmount = subtotal - totalDiscount; // 5600
	    double expectedTax = taxableAmount * taxPercent / 100; // 1064
	    double expectedTotal = taxableAmount + expectedTax; // 6664
	    System.out.println("First amount is ="+expectedTotal);
	    String First_total = driver.findElement(By.xpath("//b[contains(text(),'6.664,00')]")).getText();
	    String cleanedValue = First_total.replaceAll("[^0-9.,]", "");
	    if (cleanedValue.contains(",") && cleanedValue.contains(".")) 
	    {
	    	cleanedValue = cleanedValue.replace(".", "").replace(",", ".");
	    }
	    double uiTotal = Double.parseDouble(cleanedValue);
	    Assert.assertEquals(uiTotal, expectedTotal, "Total mismatch");	    
	    

	    // Calculation for Second Product
	    double subtotal2 = qty2 * price2;                   // 10000
	    double totalDiscount2 = qty2 * discountPerItem2;    // 400
	    double taxableAmount2 = subtotal2 - totalDiscount2; // 9600
	    double expectedTax2 = taxableAmount2 * taxPercent2 / 100; // 1824
	    double expectedTotal2 = taxableAmount2 + expectedTax2;    // 11424
	    System.out.println("Second amount is ="+expectedTotal2);
	    
	}
	@Test(priority=3)
	public void Patial_Payment() throws AWTException
	{
		//Changing the status
		driver.findElement(By.id("select2-invoice_status_id-container")).click();
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='fa fa-check']")));
	    saveBtn.click();
	    wait.until(ExpectedConditions.stalenessOf(saveBtn));
	    //Navigate to Payments
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//i[@class='fa fa-caret-down'])[4]"))).click();
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Enter Payment']"))).click();
	    
	    //Perform Partial payment
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("payment_amount"))).sendKeys("10000");
		driver.findElement(By.name("payment_note")).sendKeys("The remaining payment will be made within half an hour.");
		driver.findElement(By.id("btn-submit")).click();
		
	}
	@Test(priority=4)
	public void Complete_Payment()
	{
		//Add payment for the created invoice
		driver.findElement(By.xpath("//i[@class='fa fa-plus']")).click();
		
		//Perform payment for the remaining amount
		driver.findElement(By.id("payment_amount")).sendKeys("8088");
		driver.findElement(By.name("payment_note")).sendKeys("Payment Completed");
		driver.findElement(By.id("btn-submit")).click();
	}
	@Test(priority=5)
	public void Reports()
	{
		//Navigate to Reports
		driver.findElement(By.xpath("(//i[@class='fa fa-caret-down'])[7]")).click();
		
		//Open Payment History
		driver.findElement(By.xpath("//a[text()='Payment History']")).click();
		
		//Search/filter for the created invoice
		driver.findElement(By.id("from_date")).click();
		driver.findElement(By.xpath("//td[@class='today day']")).click();
		driver.findElement(By.id("to_date")).click();
		driver.findElement(By.xpath("//td[@class='today day']")).click();
		driver.findElement(By.name("btn_submit")).click();
	}
	@AfterClass
	public void closeBrowser() 
	{
	        driver.quit();
	}
}
