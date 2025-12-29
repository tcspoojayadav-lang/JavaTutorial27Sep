package Selenium;

import com.google.common.annotations.VisibleForTesting;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeDemo {

    ChromeDriver driver;


    public void browserSetup()
    {
     driver=new ChromeDriver();
     driver.get("https://www.saucedemo.com/");
     driver.manage().window().maximize();

    }
}
