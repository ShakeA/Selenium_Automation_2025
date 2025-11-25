package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class Annotation_Methods {

    //initialize all the global variables needed for the annotation methods

    public static WebDriver driver;
    public static ExtentReports reports;
    public static ExtentTest logger;

    @BeforeSuite
    public void setUpSuite() {
        //initialize the webdriver here
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        //define the report path here
        reports = new ExtentReports("src/main/java/HTML_Report/AutomationReport.html", true);
    }//end of setUpSuite

    @AfterSuite
    public void postActions() {
        driver.quit();
        //need to end the logger/status for all tests
        reports.endTest(logger);
        //write everything to the report
        reports.flush();
    }//end of quitSuite


    @BeforeMethod
    public void captureTestName(Method methodName) {
        //this method will capture the test name before every @Test annotation method
        logger = reports.startTest(methodName.getName());
    }//end of captureTestName






}//end of class
