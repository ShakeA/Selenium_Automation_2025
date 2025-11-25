package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_GetTitle {
    public static void main(String[] args) {

        //initiate webdriver
        WebDriver driver = new ChromeDriver();

        //navigate to google home page
        driver.navigate().to("https://www.google.com");
        //maximize the driver
        driver.manage().window().maximize();
        //capture the title of the page
        String actualTitle = driver.getTitle();

        //SOUT the actual title
        System.out.println("The actual title is: " + actualTitle);

        //verify the title is "Google"
        if(actualTitle.equals("Google")){
            System.out.println("Title matches. Test Passed!");
        } else {
            System.out.println("Title doesn't match. Test Failed!");
        }//end of else

        //quit the driver
        driver.quit();


    }//end of main
}//end of class
