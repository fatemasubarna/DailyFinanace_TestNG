package pages;

import config.Setup;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ResetPasswordPage extends Setup {
    @FindBy(partialLinkText = "Reset it here")
   public WebElement linkReset;
    @FindBy(id=":r1:")
    WebElement txtEmail;
    @FindBy(css= "[type=submit]")
    public WebElement btnResetLink;
    // ✅ CORRECT LOCATOR - From your DevTools screenshot
    @FindBy(css = "p.MuiTypography-root.MuiTypography-body1")
    public WebElement message;


    public ResetPasswordPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    public void doReset(String email){
        txtEmail.sendKeys(email);
        btnResetLink.click();

    }

    public String getSuccessMessage() {
        try {
            //WebDriver driver = null;
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(message));
            String text = message.getText().trim();
            System.out.println("🔍 Captured message: " + text);
            return text;
        } catch (Exception e) {
            System.out.println("❌ No message found: " + e.getMessage());
            return "";
        }
    }

    public String getErrorMessage() {
        try {
            //WebDriver driver = null;
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(message));
            String text = message.getText().trim();
            System.out.println("🔍 Error message: " + text);
            return text;
        } catch (Exception e) {
            System.out.println("⚠ No error message: " + e.getMessage());
            return "";
        }
    }

    // ✅ HELPER METHOD - Get any message
    public String getMessage() {
        try {
           // WebDriver driver = null;
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(message));
            return message.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    // ✅ NEW: Get HTML5 validation message for empty field
    public String getValidationMessage() {
        try {
            String validationMsg = txtEmail.getAttribute("validationMessage");
            System.out.println("🔍 Validation: " + validationMsg);
            return validationMsg;
        } catch (Exception e) {
            return "";
        }
    }


}
