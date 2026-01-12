package PageClass;

import com.microsoft.playwright.Page;

import java.awt.*;

public class HomePage {

    Page page;
    private String homepageUsername = "p.welcomepage";
    private String logo = "//img[contains(@src,'astrazeneca-logo-2.png')]";

    private String Logout = "//nav[@id=\"colSidebar\"]/ul/li[7]";

    public HomePage(Page page){
        this.page = page;
    }

    public String veryfyingUsername(){

        String HomepageUsername = page.locator(homepageUsername).first().textContent();

        System.out.println(HomepageUsername);

        return HomepageUsername;
    }

    public String verifyingLogo(){

        String logo_text = page.locator(logo).getAttribute("src");
        return logo_text;
    }

    public void clickingOnLogout(){

        page.click(Logout);
    }
}
