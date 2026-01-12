package playwrightfactory;

import com.microsoft.playwright.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PlaywrightFactory {

    Page page;
    Playwright playwright;
    BrowserContext context;
    Browser browser;

    public Page init_Playwright(String Browser){

        playwright = Playwright.create();

        switch (Browser.toLowerCase()){

            case "chromium": {
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
                context = browser.newContext();
            }

            case "firefox": {
                browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
                context = browser.newContext();
            }

            case "internet explorer": {
                browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
                context = browser.newContext();
            }

            case "chrome": {
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
                context = browser.newContext();
            }
        }
        page = context.newPage();

        page.navigate("https://www.accessaz-uat.com.au");

        return page;
        }

        public Properties property_Init()  {
            try {
            FileInputStream ip = new FileInputStream("./src/test/resources/config.properties");
            Properties prop = new Properties();

                prop.load(ip);
                return prop;

            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }

}
