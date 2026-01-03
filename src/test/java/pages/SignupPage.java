package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class SignupPage {
    @FindBy(partialLinkText = "Register")
    public WebElement linkRegister;
    @FindBy(id="firstName")
    WebElement txtFirstName;
    @FindBy(id="lastName")
    WebElement txtLastname;
   @FindBy(id="email")
    WebElement txtEmail;
    @FindBy(id="password")
    WebElement txtPassword;
    @FindBy(id="phoneNumber")
    WebElement txtPhoneNumber;
    @FindBy(id="address")
    WebElement txtAdddress;
    @FindBy(css="[type=radio]")
    List<WebElement> rbGender;
    @FindBy(css="[type=checkbox]")
    WebElement chkTerms;
    @FindBy(id="register")
    WebElement btnRegister;
//    @FindBy(css = "class=\"Toastify__progress-bar--wrp\"")
//    WebElement successfullMessage;

    public SignupPage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }
    public void doSignup(String firstname, String lastname, String email, String password, String phoneNumber, String address ){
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

//    public String getSuccessMessage() {
//        return successfullMessage.getText();
//    }
}
