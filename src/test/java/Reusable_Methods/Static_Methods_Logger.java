package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Static_Methods_Logger {

    //method to click on any element
    public static void clickMethod(WebDriver driver, String xpath, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
            status.log(LogStatus.PASS, "Successfully clicked on element " + elementName);
        } catch ( Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to click on element " + elementName + " " + e);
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





    //method to send keys on any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            element.clear();
            element.sendKeys(userValue);

            status.log(LogStatus.PASS,"Successfully sent keys on element " + elementName);
        } catch ( Exception e) {
            System.out.println("Unable to send keys on element: " + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to send keys on element " + elementName + " " + e);
        }
    }//end of send keys method



    //create a usable method to get text
    public static String getTextMethod(WebDriver driver, String xpath, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
            status.log(LogStatus.PASS, "Successfully retrieved text on element " + elementName + " and the text is " + returnValue);
        } catch ( Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to get text on element " + elementName + " " + e);
        }
        return returnValue;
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

    //method to submit on any element
    public static void submitMethod(WebDriver driver, String xpath, String elementName, ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).submit();
            status.log(LogStatus.PASS,"Succesfully submit on " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to submit on element " + elementName + " " + e);
        }
    }//end of submit method
//method to send keys to any element


}//end of class
