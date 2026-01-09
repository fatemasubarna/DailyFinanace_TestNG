package testrunner;

import config.Setup;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ResetPasswordPage;
import utils.Utils;

public class ResetPasswordTestRunner extends Setup {
@BeforeMethod
    public void navigateToHomePage() {
        driver.get("https://dailyfinance.roadtocareer.net");
    }


    @Test(priority = 1, description = "Reset password with invalid email")
    public void ResetPasswordWithInvalidEmail(){
        ResetPasswordPage resetPasswordPage = new ResetPasswordPage(driver);
        Utils.scroll(driver,500);
        resetPasswordPage.linkReset.click();
        resetPasswordPage.doReset("admin@test.com");

        // Assert error message
        String errorMessage = resetPasswordPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(), "Error message not displayed!");
        Assert.assertTrue(
                errorMessage.contains("not registered") ||
                        errorMessage.contains("Your email is not registered"),
                "Expected 'email not registered' error. Got: " + errorMessage
        );
        System.out.println("✔ Invalid email test passed: " + errorMessage);


    }

    @Test(priority = 2, description = "Reset password with empty email field")
    public void ResetPasswordWithEmptyField() {
        ResetPasswordPage resetPasswordPage = new ResetPasswordPage(driver);
        Utils.scroll(driver, 500);
        resetPasswordPage.linkReset.click();
        resetPasswordPage.doReset(" ");

        String validationMessage = resetPasswordPage.getValidationMessage();
        Assert.assertFalse(validationMessage.isEmpty(), "Validation message not displayed!");
        Assert.assertTrue(
                validationMessage.contains("Please fill out this field") ||
                        validationMessage.contains("Please fill in this field") ||
                        validationMessage.contains("fill"),
                "Expected 'Please fill out this field' validation. Got: " + validationMessage
        );
        System.out.println("✔ Empty field test passed: " + validationMessage);
    }

//    @Test(priority = 3, description = "Reset password with valid email")
//    public void ResetPasswordWithValidEmail() {
//        ResetPasswordPage resetPasswordPage = new ResetPasswordPage(driver);
//        Utils.scroll(driver, 500);
//        resetPasswordPage.linkReset.click();
//        resetPasswordPage.doReset(registeredEmail);
//
//
//        // Assert success message
//        String successMessage = resetPasswordPage.getSuccessMessage();
//        Assert.assertFalse(successMessage.isEmpty(), "Success message not displayed!");
//        Assert.assertEquals(
//                successMessage,
//                "Password reset link sent to your email",
//                "Incorrect success message!"
//        );
//        System.out.println("✔ Valid email test passed: " + successMessage);
//    }

    @Test(priority = 3, description = "Reset password with valid registered email")
    public void resetPasswordWithValidEmail() {
        // Print to console
        System.out.println("📧 Email from Utils: " + Utils.registeredEmail);

        // If null, the test will fail here
        if (Utils.registeredEmail == null) {
            Assert.fail("❌ PROBLEM: Utils.registeredEmail is NULL! Did SignupTestRunner run first?");
        }

        // Use the email
        ResetPasswordPage resetPasswordPage = new ResetPasswordPage(driver);
        Utils.scroll(driver, 500);
        resetPasswordPage.linkReset.click();
        resetPasswordPage.doReset(Utils.registeredEmail);  // 👈 Using stored email

        String successMessage = resetPasswordPage.getSuccessMessage();
        Assert.assertTrue(successMessage.contains("Password reset link sent"));
    }

        }




