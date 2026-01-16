package pages;

import config.Setup;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SignupPage extends Setup {
    @FindBy(partialLinkText = "Register")
    public WebElement linkRegister;
    @FindBy(id = "firstName")
    WebElement txtFirstName;
    @FindBy(id = "lastName")
    WebElement txtLastname;
    @FindBy(id = "email")
    WebElement txtEmail;
    @FindBy(id = "password")
    WebElement txtPassword;
    @FindBy(id = "phoneNumber")
    WebElement txtPhoneNumber;
    @FindBy(id = "address")
    WebElement txtAdddress;
    @FindBy(css = "[type=radio]")
    List<WebElement> rbGender;
    @FindBy(css = "[type=checkbox]")
    WebElement chkTerms;
    @FindBy(id = "register")
    WebElement btnRegister;
    @FindBy(id = "notifyme")
    WebElement successfullMessage;

    public SignupPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void doSignup(String firstname, String lastname, String email, String password, String phoneNumber, String address) {
        txtFirstName.sendKeys(firstname);
        txtLastname.sendKeys(lastname);
        txtEmail.sendKeys(email);
        txtPassword.sendKeys(password);
        txtPhoneNumber.sendKeys(phoneNumber);
        txtAdddress.sendKeys(address);
        rbGender.get(0).click();
        chkTerms.click();
        btnRegister.click();
    }

    public void csvSignup(String firstname, String lastname, String email,
                         String password, String phoneNumber, String address, String gender) {
        txtFirstName.sendKeys(firstname);
        txtLastname.sendKeys(lastname);
        txtEmail.sendKeys(email);
        txtPassword.sendKeys(password);
        txtPhoneNumber.sendKeys(phoneNumber);
        txtAdddress.sendKeys(address);

        // Select gender based on parameter
        if (gender.equalsIgnoreCase("Female")) {
            rbGender.get(1).click();
        } else {
            rbGender.get(0).click();
        }

        chkTerms.click();
        btnRegister.click();
    }





//wait and get message
    public String getSuccessMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(successfullMessage));
        return successfullMessage.getText().trim();
    }
}
