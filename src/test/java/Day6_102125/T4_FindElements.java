package Day6_102125;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T4_FindElements {  public static void main(String[] args) throws InterruptedException {

    //ChromeOptions is a command  in selenium that utilizes some pre conditions for your chrome browser/driver

    //initialize ChromeOptions object
    ChromeOptions options = new ChromeOptions();
    //add maximized argument to ChromeOptions
    options.addArguments("start-maximized");
    //add incognito argument to ChromeOptions
    options.addArguments("incognito");
    //add headless argument to ChromeOptions
    //options.addArguments("headless"); //commented out to see the browser action

    //define the webdriver with chrome options
    WebDriver driver = new ChromeDriver(options);

    //navigate to UHC home page
    System.out.println("Navigating to UHC home page");
    driver.navigate().to("https://www.uhc.com");

    Thread.sleep(3000);

    //click on Shop insurance link using xpath text function
    driver.findElement(By.xpath("//*[text()='Shop insurance']")).click();

    //click on health insurance plans link
    driver.findElements(By.xpath("//*[text()='Health insurance plans']")).get(2).click();

    //quit the driver
    driver.quit();

}//end of main
}//end of class
