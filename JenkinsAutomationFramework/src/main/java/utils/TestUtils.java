package utils;
import java.io.File;
import java.io.IOException;


import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


public class TestUtils {

	public static void takeScreenshot(WebDriver driver, String name) {
		try {
			// Implement screenshot logic using TakesScreenshot interface
			File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			// Save the screenshot to desired location	
			FileHandler.copy(src, new File("reports/screenshots/" + name + ".png"));
			} catch (IOException e) {
				e.printStackTrace();
				
		}
	}
}// Placeholder for screenshot logic
	

		
