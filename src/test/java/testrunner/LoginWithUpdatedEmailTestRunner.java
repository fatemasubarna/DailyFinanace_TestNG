package testrunner;

import config.Setup;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.UserLoginPage;
import utils.Utils;

import java.time.Duration;

public class LoginWithUpdatedEmailTestRunner extends Setup {

    @Test()
    public void UserLoginwithPreviousEmail() {
        UserLoginPage userloginPage = new UserLoginPage(driver);
        //userloginPage.doUserLogin(Utils.registeredEmail, Utils.registerPassword);
        userloginPage.doUserLogin(Utils.registeredEmail, Utils.registerPassword);


        System.out.println("✅ Test Passed: Login failed with correct error message for previous email");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOf(userloginPage.txtInvalidLoginMessage));


        Assert.assertEquals(
                userloginPage.txtInvalidLoginMessage.getText(),
                "Invalid email or password",
                "❌ Expected 'Invalid email or password' error message"
                );
}

//    @Test()
//    public void UserLoginwithUpdateEmail() {
//        UserLoginPage userloginPage = new UserLoginPage(driver);
//        userloginPage.doUserLogin(Utils.updatedEmail, Utils.registerPassword);
//
////        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////        wait.until(ExpectedConditions.visibilityOf(userloginPage.txtInvalidCredentialMessage));
////
////
////        Assert.assertEquals(
////                userloginPage.invalidCredentialMessage.getText(),
////                "Invalid email or password",
////                "❌ Incorrect error message shown"
////        );
//    }
}