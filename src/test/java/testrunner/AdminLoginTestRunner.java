package testrunner;

import config.Setup;
import org.testng.annotations.Test;
import pages.LoginPage;

public class AdminLoginTestRunner extends Setup {
    @Test
    public void AdminLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.doLogin("admin@test.com","admin123");
    }

}
