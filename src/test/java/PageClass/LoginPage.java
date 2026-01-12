package PageClass;

import com.microsoft.playwright.Page;
import playwrightfactory.PlaywrightFactory;

import java.util.Properties;

public class LoginPage {

    Page page;
    PlaywrightFactory fact;
    Properties prop;
    private String Username = "input#username";
    private String Password = "input#password";
    private String Login = "button#customButton";

    public LoginPage(Page page) {

        this.page = page;
    }

    public void entering_BA_Username(String username) {

        fact = new PlaywrightFactory();
        page.fill(Username, username);

    }

    public void entering_BA_Password(String password) {

        prop = fact.property_Init();
        page.fill(Password, password);
    }

    public HomePage clicking_On_Login() {

        page.click(Login);
        return new HomePage(page);
    }

    public void entering_HCP_Username() {

        page.fill(Username, prop.getProperty("HCPUsername"));

    }

    public void entering_HCP_Password() {

        page.fill(Password, prop.getProperty("HCPPassword"));
    }

}
