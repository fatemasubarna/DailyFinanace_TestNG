package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class Utils {
    public static String registeredEmail;
    public static String registerPassword;
    public static String updatedEmail;

    public static int randomId(int min, int max) {
        double randomId = Math.random() * (max - min) + min;
        return (int) randomId;
    }

    public static void scroll(WebDriver driver, int px) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0," + px + ")");


    }





}
