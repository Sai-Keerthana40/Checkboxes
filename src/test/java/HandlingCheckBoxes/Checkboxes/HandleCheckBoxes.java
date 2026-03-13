package HandlingCheckBoxes.Checkboxes;
import java.util.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {
	public static void main(String args[]) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/checkbox");
		driver.manage().window().maximize();
		List<WebElement> checkboxes=driver.findElements(By.xpath("//span[@class='rct-checkbox']"));
		for(int i=0;i<checkboxes.size();i++) {
			checkboxes.get(i).click();
		}
		for(WebElement checkbox:checkboxes) {
			checkbox.click();
		}
		System.out.println(checkboxes.size());
	}
}