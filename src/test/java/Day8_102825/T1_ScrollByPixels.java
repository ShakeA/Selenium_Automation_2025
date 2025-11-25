package Day8_102825;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_ScrollByPixels {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing home
        driver.navigate().to("https://www.mortgagecalculator.org");

        Thread.sleep(2500);

        //call scroll method
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        //scroll down by 500 pixels
        jse.executeScript("scroll(0,500)");

        Thread.sleep(2500);
        //scroll up by 500 pixels
        jse.executeScript("scroll(0,-500)");

        //quit driver
        driver.quit();






    }//end of main
}//end of class
