package Day4_101425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_Relative_Xpath {
    public static void main(String[] args) throws InterruptedException {

        //initiate and define the webdriver
        WebDriver driver = new ChromeDriver();

        //navigate to Bing
        driver.navigate().to("https://www.bing.com");
        driver.manage().window().maximize(); //optional
        Thread.sleep(3000);

        //enter a keyword on the search field
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("sports");

        //Click on search icon
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id='search_icon']")).click();

        driver.quit();

    }//end of main
}//end of class
