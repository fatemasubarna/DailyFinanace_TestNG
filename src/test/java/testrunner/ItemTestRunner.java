package testrunner;

import config.Setup;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ItemPage;
import pages.UserLoginPage;
import utils.Utils;

import java.util.UUID;

public class ItemTestRunner extends Setup {
    ItemPage itemPage;
    UserLoginPage userLogin;

    @Test(description = "Add 2 items (all fields & mandatory fields) and verify item list")
    public void addTwoItemsAndVerify() {
        // Initialize page objects
        userLogin = new UserLoginPage(driver);
        itemPage = new ItemPage(driver);

        // Login

        userLogin.doUserLogin(Utils.registeredEmail, Utils.registerPassword);

        // Generate unique item names
        String  itemAllFields = "ItemAll_" + UUID.randomUUID().toString().substring(0, 5);
        String itemMandatory = "ItemMandatory_" + UUID.randomUUID().toString().substring(0, 5);

        // Add first item with all fields
        itemPage.clickAddCost();
        itemPage.addItemAllFields(itemAllFields, "500", "Office expense");

        // Add second item with only mandatory fields
        itemPage.clickAddCost();
        itemPage.addItemMandatoryFields(itemMandatory, "300");

        // Assertions
        Assert.assertTrue(itemPage.isItemPresent(itemAllFields), "❌ Item with all fields is not displayed!");
        Assert.assertTrue(itemPage.isItemPresent(itemMandatory), "❌ Item with mandatory fields is not displayed!");
        Assert.assertEquals(itemPage.getItemCount(), 2, "❌ Item count mismatch! Expected 2 items.");
    }
}
