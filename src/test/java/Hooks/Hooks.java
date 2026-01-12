package Hooks;

import TestContext.TestContext;
import com.microsoft.playwright.Page;
import playwrightfactory.PlaywrightFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.util.List;
import java.util.Properties;

public class Hooks {

    private final TestContext context;
    private PlaywrightFactory factory;
    private Properties prop;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp() {
        factory = new PlaywrightFactory();
        prop = factory.property_Init();
        Page page = factory.init_Playwright(prop.getProperty("browser"));
        context.setPage(page);
        context.setProperties(prop);
    }

    @After
    public void tearDown() {
        context.getPage().context().browser().close();
    }

    @AfterStep
    public void takesScreenshot(Scenario scenario){

        List<byte[]> screenshots = context.getScreenshots();

        for (byte[] shot : screenshots) {
            scenario.attach(shot, "image/png", "Step Screenshot");
        }

        context.clearScreenshots();

        if(scenario.isFailed()){

            byte[] scr = context.getPage().screenshot(new Page.ScreenshotOptions().setFullPage(true));
            scenario.attach(scr, "image/png", "Failure Screenshot");
        }
    }


}
