package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T2_ChromeOptions {
    public static void main(String[] args) {
        //ChromeOptions is a command  in selenium that utilizes some pre conditions for your chrome browser/driver

        //initialize ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add maximized argument to ChromeOptions
        options.addArguments("start-maximized");
        //add incognito argument to ChromeOptions
        options.addArguments("incognito");
        //add headless argument to ChromeOptions
        //options.addArguments("headless"); //commented out to see the browser action

        // define the websdriver with chromeoptions
        WebDriver driver = new ChromeDriver(options);

        //Navigate to bring home page
        System.out.println("Navigating to Bing home page");
        driver.navigate().to("https://www.bing.com");

        //quit the driver
        driver.quit();

    }//end of main
}//end of class
