package testrunner;

import config.Setup;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class AdminLoginTestRunner extends Setup {
    LoginPage loginPage = new LoginPage(driver);
    DashboardPage dashboardPage = new DashboardPage(driver);


    @Test (priority = 1, description = "Admin login")
    public void AdminLogin(){
        LoginPage loginPage = new LoginPage(driver);

        loginPage.doLogin("admin@test.com","admin123");
    }

    @Test(priority = 2, description = "Admin login with System Property")
    public void adminLoginWithSystemProperty() {
        loginPage.doLogin(System.getProperty("email"), System.getProperty("password"));
        dashboardPage.logout();


    }

    @Test(priority = 3, description = "User login using data from JSON file")
    public void userLoginWithJson() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.navigatingToLoginPage();
        loginPage.doLogin(utils.JsonIO.readingUserInformation(0, "email"), utils.JsonIO.readingUserInformation(0, "password"));
        //dashboardPage.userTableTitleAssertion();
        dashboardPage.logout();
    }




}
