package AutomationDemo.AutomationDemo;
 import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class AlertBox {

	public static void main(String[] args) throws InterruptedException {

      WebDriver driver=new ChromeDriver();
      
      driver.get("https://www.leafground.com/alert.xhtml");
      
      Thread.sleep(3000);
      
      driver.manage().window().maximize();
      
      driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[6]")).click();
      
      //driver.findElement(By.xpath("//input[@name='submit']")).click(); 
      
      Thread.sleep(3000);
      
      Alert alt=driver.switchTo().alert();
      
      
      
      //alt.dismiss();
      
      Thread.sleep(3000);
      
     alt.sendKeys("welcome in selenium");
     
     Thread.sleep(3000);
     
     alt.accept();
      
     //String abc= alt.getText();
     
     //System.out.println(abc);
     
     
      
      
      
      
     
      Thread.sleep(5000);
      
      driver.close();
		

	}

}
