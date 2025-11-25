package Day7_102725;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T3_Contains {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bring home
        driver.navigate().to("https://www.bing.com");

        //wait a few seconds
        Thread.sleep(2000);

        //using contains, click on the copilot link
        driver.findElements(By.xpath("//*[contains(@class,'scope')]")).get(2).click();

        //quit driver
        driver.quit();






    }//end of main
}//end of class


