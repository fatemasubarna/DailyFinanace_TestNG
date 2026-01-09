package testrunner;

import config.Setup;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.UserLoginPage;
import utils.Utils;

public class UserLoginTestRunner extends Setup {
        @Test
        public void UserLogin(){
            UserLoginPage loginPage = new UserLoginPage(driver);
            loginPage.doUserLogin(Utils.registeredEmail,Utils.registerPassword);
        }

    }

