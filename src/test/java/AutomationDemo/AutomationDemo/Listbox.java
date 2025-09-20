package AutomationDemo.AutomationDemo;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class Listbox {

	
		public static void main(String[] args) throws InterruptedException {
		

			WebDriver driver =new ChromeDriver();

			driver.manage().window().maximize();

			driver.get("https://techcanvass.com/Examples/multi-select.html");


			WebElement a  = driver.findElement(By.xpath("//select[@id='multiselect']"));
			Select  s = new Select(a);
			//s.selectByIndex(1);
			//s.selectByIndex(3);
			//s.selectByIndex(5);
			
			List<WebElement> b = s.getOptions();
			int c =b.size();//6
			//System.out.println(c);

			for(int i=0;i<=c-1;i++) {//0,1,2,3,4,5,
			String d =b.get(i).getText();
			System.out.println(d);//volvo

			}

			
			Thread.sleep(3000);
		
			driver.close();



	}

}
