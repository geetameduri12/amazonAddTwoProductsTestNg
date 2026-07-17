//Open AMazon->Add two products. Remove one. Verify only one remains.  Write using TestNG push your code to your repo.
package amazonAddTwoProductsTestNg;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddtwoProducts extends BaseTestAddTwoProducts
{
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	@Test
	  public void amazonShoes() throws InterruptedException 
	  {
		WebElement shoes = driver.findElement(By.id("twotabsearchtextbox"));
		wait.until(ExpectedConditions.visibilityOf(shoes));
		shoes.sendKeys("Shoes"+Keys.ENTER);
		
		WebElement searchingProduct= driver.findElement(By.id("nav-search-submit-button"));
		wait.until(ExpectedConditions.elementToBeClickable(searchingProduct));
	      searchingProduct.click();
	      
	      WebElement firstProduct= driver.findElement(By.xpath("(//a[@class='a-link-normal s-no-outline'])[1]"));
	      wait.until(ExpectedConditions.elementToBeClickable(firstProduct));
	      firstProduct.click();

	      Set<String> pcid=driver.getWindowHandles();
	      Iterator<String> pc=        pcid.iterator();
	              String parentid=                        pc.next();
	              String childid=                        pc.next();
	      
	      driver.switchTo().window(childid);
	      Thread.sleep(3000);

	      WebElement addtocart1 = driver.findElement(By.id("add-to-cart-button"));
	      wait.until(ExpectedConditions.elementToBeClickable(addtocart1));
	      addtocart1.click();
	      Thread.sleep(3000);
	      driver.close();
	      
	      driver.switchTo().window(parentid);
	      
	      WebElement handbag=driver.findElement(By.id("twotabsearchtextbox"));
			wait.until(ExpectedConditions.visibilityOf(handbag));
			handbag.clear();
			Thread.sleep(3000);
			
			handbag.sendKeys("HandBag"+Keys.ENTER);
		      
		      WebElement secondproduct= driver.findElement(By.xpath("(//a[@class='a-link-normal s-no-outline'])[1]"));
		      wait.until(ExpectedConditions.elementToBeClickable(secondproduct));
		      secondproduct.click();
		      Thread.sleep(3000);
		   
		      Set<String> pcid1=driver.getWindowHandles();
		      Iterator<String> pc1=   pcid1.iterator();
		              String parentid1=   pc1.next();
		              String childid1=   pc1.next();
		      
		      driver.switchTo().window(childid1);
		      Thread.sleep(3000);

		      WebElement addtocart2 = driver.findElement(By.id("add-to-cart-button"));
		      wait.until(ExpectedConditions.elementToBeClickable(addtocart2));
		      addtocart2.click();
		      Thread.sleep(3000);

		      
		      WebElement cart = driver.findElement(By.id("nav-cart"));
		        wait.until(ExpectedConditions.elementToBeClickable(cart));
		        cart.click();
		        Thread.sleep(3000);
		        
		        WebElement delete = driver.findElement(By.xpath("(//input[@value='Delete'])[1]"));
		        wait.until(ExpectedConditions.elementToBeClickable(delete));
		        delete.click();
		        Thread.sleep(3000);

		        // Verify only one product remains
		        List<WebElement> products = driver.findElements(By.xpath("//div[@data-name='Subtotals']/span[@id='sc-subtotal-label-buybox']"));

		        Assert.assertEquals(products.size(), 1,"Verified Successfully - Only one product remains in cart.");

		        
		
		
}
}
