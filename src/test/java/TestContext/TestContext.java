package TestContext;

import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class TestContext {

    private Page page;

    private Properties prop;
    private List<byte[]> screenshots = new ArrayList<>();

    public Page getPage() {
        return page;
    }
    public void setPage(Page page) {
        this.page = page;
    }
    public Properties getProperties() {
        return prop;
    }
    public void setProperties(Properties properties) {
        this.prop = properties;
    }

    public void addScreenshot(byte[] screenshot) {
        screenshots.add(screenshot);
    }

    public List<byte[]> getScreenshots() {
        return screenshots;
    }

    public void clearScreenshots() {
        screenshots.clear();
    }
}
