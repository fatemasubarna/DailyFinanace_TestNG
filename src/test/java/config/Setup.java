package config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.time.Duration;
import java.util.List;

public class Setup {
 public static WebDriver driver;

    @BeforeTest
    public void setup (){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://dailyfinance.roadtocareer.net/");


    }

    public void assertionEqual(WebElement element, String expectedText) {
        Assert.assertEquals(element.getText(), expectedText);
    }


    @AfterTest
    public void tearDown(){
       // driver.quit();
    }
}
