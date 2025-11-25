package Day7_102725;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_WebElement_Mlcalc {
    public static void main(String[] args) throws InterruptedException {
        //setup chromeoptions to maximized and incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized","incognito");
        WebDriver driver = new ChromeDriver(options);

        //Navigate to mlcalc home page
        driver.navigate().to("https://www.mlcalc.com");

        //wait a few seconds to normalize the automation speed
        Thread.sleep(3000);

        //clear and then enter a new Purchase Price value of 400000
        WebElement pPrice = driver.findElement(By.xpath("//*[@id='ma']"));

        //clear the field
        pPrice.clear();

        //type new purchase price
        pPrice.sendKeys("400000");

        Thread.sleep(2000);

        //driver quit
        driver.quit();



    }//end of main
}//end of class
