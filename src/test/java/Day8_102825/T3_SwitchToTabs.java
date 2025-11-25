package Day8_102825;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T3_SwitchToTabs {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing home
        driver.navigate().to("https://www.fideliscare.org");

        //wait a few seconds to normalize automation speed
        Thread.sleep(2000);

        //click to find a shop plan
        driver.findElements(By.xpath("//*[text()='Shop For a Plan']")).get(0).click();

        Thread.sleep(2000);
        //click on second shop for a plan
        driver.findElements(By.xpath("//*[text()='Shop for a Plan']")).get(0).click();

        //Scroll to the element in order to click on search which will open a new tab
        //call scroll method
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        //scroll by text before the search link
        WebElement element = driver.findElement(By.xpath("//*[contains(text(),'Search for a medical professional')]"));
        jse.executeScript("arguments[0].scrollIntoView(true);", element);

        //click on search link
        driver.findElements(By.xpath("//*[contains(text(),'Search')]")).get(5).click();

        //store your tabs into an ArrayList
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        //switch to tab 2
        driver.switchTo().window(tabs.get(1));

        //enter a zip code on search field for tab 2
        driver.findElement(By.xpath("//*[@id='searchLocation']")).sendKeys("11218");


        Thread.sleep(2000);
        //quit driver
        driver.quit();

    }//end of main
}//end of class
