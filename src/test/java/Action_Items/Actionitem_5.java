package Action_Items;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class Actionitem_5 {
    public static void main(String[] args) throws InterruptedException {

        //initialize the Chrome options
        ChromeOptions options = new ChromeOptions();
        //add maximized argument to ChromeOptions
        options.addArguments("start-maximized");
        //add incognito argument to ChromeOptions
        options.addArguments("incognito");

        //define the WebDriver with Chrome driver
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        //create and ArrayList with 2 values for zipCode, policyStart, firstName, lastName, dob, coFirstName, coLastName, coDob
        ArrayList<String> zipCode = new ArrayList<>();
        zipCode.add("77598");
        zipCode.add("77034");

        ArrayList<String> policyStart = new ArrayList<>();
        policyStart.add("11/15/2025");
        policyStart.add("12/01/2025");

        ArrayList<String> firstName = new ArrayList<>();
        firstName.add("Jay");
        firstName.add("Jonathan");

        ArrayList<String> lastName = new ArrayList<>();
        lastName.add("John");
        lastName.add("Doe");

        ArrayList<String> dob = new ArrayList<>();
        dob.add("01/15/1985");
        dob.add("02/20/1990");

        ArrayList<String> coFirstName = new ArrayList<>();
        coFirstName.add("Jane");
        coFirstName.add("Janet");

        ArrayList<String> coLastName = new ArrayList<>();
        coLastName.add("Smith");
        coLastName.add("Johnson");

        ArrayList<String> coDob = new ArrayList<>();
        coDob.add("03/25/1987");
        coDob.add("04/30/1992");


        //create a for loop to iterate through the ArrayList
        for (int i = 0; i < 5; i++) {

            //navigate to statefarm home page
            driver.navigate().to("https://www.statefarm.com");

            Thread.sleep(2500);

            try {

                //click on get a quote link
                driver.findElement(By.xpath("//*[text()='Get a Quote']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Get a Quote link " + e);

            }
            Thread.sleep(2000);
            //select dropdown as homeowners
            try {
                driver.findElement(By.xpath("//*[@name='productName']")).click();

            } catch (Exception e) {
                System.out.println("Unable to select homeowners from dropdown " + e);
            }
            Thread.sleep(2000);

            try {
                //enter zip code
                driver.findElement(By.xpath("//*[@name='zip']")).sendKeys(zipCode.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter zip code " + e);
            }










        }//end of for loop

        driver.quit();











    }//end of main
}//end of class
