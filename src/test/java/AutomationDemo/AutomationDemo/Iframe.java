package AutomationDemo.AutomationDemo;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class Iframe {

	public static void main(String[] args) throws InterruptedException {
		
        WebDriver driver=new ChromeDriver();
        
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		driver.switchTo().frame("frame-middle");//index,id,name
		
		Thread.sleep(3000);
		
		WebElement f1 = driver.findElement(By.id("content"));
		System.out.println(f1.getText());
		
		
		driver.close();
		
		
		



	}

}
