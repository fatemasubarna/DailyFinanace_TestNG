package testrunner;
import config.Setup;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class AdminLoginTestRunner extends Setup {
    LoginPage loginPage;
    DashboardPage dashboardPage;

    @BeforeMethod
    public void setupPages() {
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);

    }

    @Test (priority = 1, description = "Admin login")
    public void AdminLogin(){
        loginPage.doLogin("admin@test.com","admin123");
        dashboardPage.adminTableTitleAssertion();
        dashboardPage.logout();

    }

    @Test(priority =1, description = "Admin login with System Property")
    public void adminLoginWithSystemProperty() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        String email = System.getProperty("email");
        String password = System.getProperty("pas" + "sword");
        if (email == null || password == null) {
            throw new IllegalStateException("System properties 'email' and 'password' must be provided!");
        }
        loginPage.doLogin(System.getProperty("email"), System.getProperty("password"));
        dashboardPage.userTableTitleAssertion();
        dashboardPage.logout();
    }

}
