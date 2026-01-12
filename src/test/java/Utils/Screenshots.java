package Utils;

import TestContext.TestContext;
import com.microsoft.playwright.Page;
import io.cucumber.java.Scenario;

import java.nio.file.Paths;

public class Screenshots {

    TestContext testContext;

    public Screenshots(TestContext testContext){
        this.testContext = testContext;
    }

    public byte[] takeScreenshot(String name) {

        byte[] screenshot = testContext.getPage().screenshot(
                new Page.ScreenshotOptions()
                        .setPath(Paths.get("test-output/ExtentReport/screenshots/" + name + ".png"))
                        .setFullPage(true)
        );

        return screenshot;

    }

}
