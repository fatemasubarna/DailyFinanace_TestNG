package pages;

import config.Setup;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends Setup {
    @FindBy(id="email")
    WebElement txtEmail;
    @FindBy(id="password")
    WebElement txtPassword;
    @FindBy(css = "[type=submit]")
    WebElement btnLoginSubmit;

    @FindBy(xpath = "//p[contains(text(),'Invalid email or password')]")
    public WebElement txtInvalidLoginMessage;


    public LoginPage(WebDriver driver){
        PageFactory.initElements(driver, this);

    }
    public static void navigatingToLoginPage() {Setup.driver.get("https://dailyfinance.roadtocareer.net/");
    }


    public void doLogin(String email, String password){
        txtEmail.sendKeys(email);
        txtPassword.sendKeys(password);
        btnLoginSubmit.click();

    }

}