package AutomationDemo.AutomationDemo;
  import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class ScreenShot {

	public static void main(String[] args) throws IOException {

    WebDriver driver=new ChromeDriver();
    
      driver.get("https://www.google.com");
      
      driver.manage().window().maximize();
      
      File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
      
      File d=new File("C:\\Users\\DELL\\eclipse-workspace\\Automation_July2025Batch\\Screenshots\\Google.png");
      
      FileUtils.copyFile(s, d);
      
      driver.close();      
      

	}

}
