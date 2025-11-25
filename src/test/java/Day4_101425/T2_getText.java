package Day4_101425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_getText {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        //navigate to Bing
        driver.navigate().to("https://www.bing.com");
        driver.manage().window().maximize(); //optional
        Thread.sleep(3000);

        //enter a keyword on the search field
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("cricket");

        //Click on search icon
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id='search_icon']")).click();

        //capture the search results and print it
        String results = driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();
        System.out.println("Result is: " + results);

        driver.quit();


    }//end of main
}//end of class
