package testrunner;

import com.github.javafaker.Faker;
import config.Setup;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SignupPage;
import utils.Utils;

public class SignupTestRunner extends Setup {
    @Test
    public void userRegistration(){
        SignupPage signupPage = new SignupPage(driver);
        Utils.scroll(driver, 500);
        signupPage.linkRegister.click();
        Faker faker =new Faker();
        String firstname=faker.name().firstName();
        String lastname=faker.name().lastName();
        String fullname= firstname + " " + lastname;
        String email= "gmailuser"+Utils.randomId(100, 999)+"@gmail.com";
        //String email=faker.internet().emailAddress().toLowerCase();
        String password="1234";
        String phoneNumber="0130"+ Utils.randomId(1000000, 9999999);
        String address=faker.country().capital();
        signupPage.doSignup(firstname,lastname,email,password,phoneNumber,address);


//        // Assert success message
//        String actualMessage = signupPage.getSuccessMessage();
//        String expectedUser = fullname; // "Chadwick Browning" in your screenshot
//
//        Assert.assertTrue(
//                actualMessage.contains("registered successfully"),
//                "Success message not displayed!"
//        );
//
//        Assert.assertTrue(
//                actualMessage.contains(expectedUser),
//                "User name not found in success message!"
//        );
//
//        System.out.println("✔ Registration successful: " + actualMessage);
    }
    }


