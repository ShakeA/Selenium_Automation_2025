package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T2_Dropdown_Xpath_Click {public static void main(String[] args) throws InterruptedException {
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();

    //loop through list of months using ArrayList by passing the list values in your xpath text
    ArrayList<String> monthsList = new ArrayList<>();
    monthsList.add("Jan");
    monthsList.add("Feb");
    monthsList.add("Mar");
    monthsList.add("Apr");
    monthsList.add("May");
    monthsList.add("Jun");
    monthsList.add("Jul");
    monthsList.add("Aug");
    monthsList.add("Sep");
    monthsList.add("Oct");
    monthsList.add("Nov");
    monthsList.add("Dec");

    /* this is where you put in a summary of comments
    or here
     */


    for(int i=0; i< monthsList.size(); i++) {
        //navigate to mortgage calculator
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2500);

        //select december from the start of month dropdown

        driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
        driver.findElement(By.xpath("//*[text()='" + monthsList.get(i) + "']")).click();
        Thread.sleep(1500);
    }//end of loop

    //navigate to mortgage calculator
    //driver.navigate().to("https://www.mortgagecalculator.org");
    //Thread.sleep(2500);

    //select december from the start of month dropdown

    //driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
    //driver.findElement(By.xpath("//*[text()='Dec']")).click();
    Thread.sleep(2500);
    //to prevent exit code loading issue, use driver.quit on your final run
    driver.quit();

}//end of main

}//end of class
