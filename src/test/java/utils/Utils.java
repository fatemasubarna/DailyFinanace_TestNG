package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static config.Setup.driver;

public class Utils {
    public static String registeredEmail;
    public static String registerPassword;
    public static String updatedEmail="";

    public static int randomId(int min, int max) {
        double randomId = Math.random() * (max - min) + min;
        return (int) randomId;
    }

    public static void scroll(WebDriver driver, int px) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0," + px + ")");
    }

    /**
     * Helper method to set input value with React/Material-UI event triggering
     * Clears first, then uses sendKeys
     */
    public static void setInputValue(WebElement element, String value) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Clear the field first
        js.executeScript("arguments[0].value = '';", element);

        // Use sendKeys to set the value (better for React)
        element.sendKeys(value);

        // Trigger React events
        js.executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", element);
        js.executeScript("arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", element);
    }

    /**
     * Clear input field using JavaScript
     */
    public static void clearInputField(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = '';", element);
        js.executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", element);
        js.executeScript("arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", element);
    }

    /**
     * Update React input field directly using pure JavaScript
     * Best for Material-UI fields that don't clear properly (like update/edit forms)
     */
    public static void updateReactInput(WebElement element, String value) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Set value directly with JavaScript
        js.executeScript("arguments[0].value = arguments[1];", element, value);

        // Trigger React events
        js.executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", element);
        js.executeScript("arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", element);
    }
}