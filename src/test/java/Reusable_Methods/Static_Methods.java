package Reusable_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Static_Methods {

    //method to click on any element
    public static void clickMethod(WebDriver driver,String xpath, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
        } catch ( Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
        }
    }//end of click method

    // method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver,String xpath, int index, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try{
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
        } catch ( Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
        }
    }//end of click method by index

    // method to send keys to any element
    public static void sendKeysMethod(WebDriver driver,String xpath, String userValue, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
        } catch ( Exception e) {
            System.out.println("Unable to send keys on element " + elementName + " " + e);
        }
    }//end of send keys method

    //create a usable method to get text
    public static String getTextMethod(WebDriver driver, String xpath, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String textValue = "";
        try{
            textValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
        } catch ( Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
        }
        return textValue;
    }//end of get text method

    // create a reusable method for chrome options
    public static WebDriver chromeDriverConnection(){
        //import chrome options
        org.openqa.selenium.chrome.ChromeOptions options = new org.openqa.selenium.chrome.ChromeOptions();
        //add maximized argument to ChromeOptions
        options.addArguments("start-maximized");
        //add incognito argument to ChromeOptions
        options.addArguments("incognito");
        //add headless argument to ChromeOptions
        //options.addArguments("headless"); //commented out to see the browser action

        //define the webdriver with chrome options
        WebDriver driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        return driver;
    } //end of chrome driver connection method

    // reusable method for Close Driver
    public static void closeDriver(WebDriver driver){
        driver.quit();
    }//end of close driver method

public static ChromeOptions getChromeOptions() {
    //import chrome options
    ChromeOptions options = new ChromeOptions();
    //add maximized argument to ChromeOptions
    options.addArguments("start-maximized");
    //add incognito argument to ChromeOptions
    options.addArguments("incognito");
    //add headless argument to ChromeOptions
    options.addArguments("headless"); //commented out to see the browser action
    return options;
} //end of get chrome options method

















}//end of class
