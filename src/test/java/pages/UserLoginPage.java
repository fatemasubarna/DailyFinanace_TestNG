package pages;

import config.Setup;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserLoginPage extends Setup {
        @FindBy(id="email")
        WebElement txtEmail;
        @FindBy(id="password")
        WebElement txtPassword;
        @FindBy(css = "[type=submit]")
        WebElement btnSubmit;

        public UserLoginPage(WebDriver driver){
            PageFactory.initElements(driver, this);

        }

        public void doUserLogin(String email, String password){
            txtEmail.sendKeys(email);
            txtPassword.sendKeys(password);
            btnSubmit.click();

        }

    }




