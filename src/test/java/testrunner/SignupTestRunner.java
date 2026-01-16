package testrunner;

import com.github.javafaker.Faker;
import config.RegisterDataSet;
import config.Setup;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SignupPage;
import utils.Utils;

public class SignupTestRunner extends Setup {
    @Test
    public void userRegistration() {
        SignupPage signupPage = new SignupPage(driver);
        Utils.scroll(driver, 500);
        signupPage.linkRegister.click();
        Faker faker = new Faker();
        String firstname = faker.name().firstName();
        String lastname = faker.name().lastName();
        String fullname = firstname + " " + lastname;
        String email = "gmailuser" + Utils.randomId(100, 999) + "@gmail.com";
        String password = "1234";
        String phoneNumber = "0130" + Utils.randomId(1000000, 9999999);
        String address = faker.country().capital();

        // Perform signup
        signupPage.doSignup(firstname, lastname, email, password, phoneNumber, address);

        //  Store email & password in Utils for later steps
        Utils.registeredEmail = email;
        Utils.registerPassword = password;

//        // ASSERT SUCCESS MESSAGE
//        String actualMessage = signupPage.getSuccessMessage();
//
//        Assert.assertTrue(
//                actualMessage.contains("registered successfully"),
//                "❌ User registration failed"
//        );
//
//        System.out.println("✔ Registration Successful for: " + fullname);
//        System.out.println("✔ Toast Message: " + actualMessage);
       }

    @Test(dataProvider = "RegisterDataSet", dataProviderClass = RegisterDataSet.class)
    public void userRegistrationFromCSV(String firstName, String lastName, String email,
                                        String password, String phone, String address,
                                        String gender, String termsAccepted) {
        SignupPage signupPage = new SignupPage(driver);
        Utils.scroll(driver, 500);
        signupPage.linkRegister.click();

        // Perform signup with CSV data
        signupPage.csvSignup(firstName, lastName, email, password, phone, address, gender);

        // Store credentials
        Utils.registeredEmail = email;
        Utils.registerPassword = password;

//        // Verify success message
//        String actualMessage = signupPage.getSuccessMessage();
//        Assert.assertTrue(
//                actualMessage.contains("registered successfully"),
//                "✗ Registration failed for: " + email
//        );
//
//        System.out.println("✓ Registration Successful for: " + firstName + " " + lastName);
//        System.out.println("  Email: " + email);
//        System.out.println("  Gender: " + gender);
    }


    }



