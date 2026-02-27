package Steps;

import com.aventstack.extentreports.*;
import io.cucumber.java.*;
import utils.CommonMethods;
import utils.ExtentManager;

public class Hooks extends CommonMethods {

    public static ExtentReports extent = ExtentManager.getInstance();
    public static ExtentTest test;

    @Before
    public void start(Scenario scenario){

        openBrowserAndLaunchApplication();

        test = extent.createTest(scenario.getName());
    }

    @After
    public void end(Scenario scenario){

        byte[] pic;

        if(scenario.isFailed()) {

            String screenshotName = "failed/" + scenario.getName();

            pic = takeScreenshot(screenshotName);

            scenario.attach(pic,"image/png",scenario.getName());

            String screenshotPath = System.getProperty("user.dir") +
                    "/target/screenshots/" + screenshotName + ".png";

            Hooks.test.fail("Test Failed")
                    .addScreenCaptureFromPath(screenshotPath);

        } else {

            pic = takeScreenshot("passed/" + scenario.getName());

            scenario.attach(pic,"image/png",scenario.getName());

            Hooks.test.pass("Test Passed");
        }

        Hooks.extent.flush();
        closeBrowser();
    }
}