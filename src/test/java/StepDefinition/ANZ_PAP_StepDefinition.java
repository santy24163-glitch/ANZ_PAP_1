package StepDefinition;

import PageClass.HomePage;
import PageClass.LoginPage;
import TestContext.TestContext;
import Utils.Screenshots;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import playwrightfactory.PlaywrightFactory;

public class ANZ_PAP_StepDefinition {

    TestContext context;
    LoginPage login;
    HomePage home;
    PlaywrightFactory fact;
    Screenshots screenshots;
    Scenario scenario;
    public ANZ_PAP_StepDefinition(TestContext context){
        this.context = context;
        screenshots = new Screenshots(context);
    }

    @Given("User is in LoginPage")
    public void user_is_in_login_page() {

        System.out.println("User logged in successfully");

    }
    @When("User enters username and password")
    public void user_enters_username_and_password() {

        login = new LoginPage(context.getPage());

        login.entering_BA_Username(context.getProperties().getProperty("BAUsername"));
        context.addScreenshot(screenshots.takeScreenshot("Username"));
        login.entering_BA_Password(context.getProperties().getProperty("BAPassword"));
        context.addScreenshot(screenshots.takeScreenshot("Password"));

    }
    @And("clicks on Login")
    public void clicks_on_login() {

        home = login.clicking_On_Login();

    }

    @Then("user should be navigated inside ANZ_PAP application")
    public void user_should_be_navigated_inside_anz_pap_application() {

        String username = home.veryfyingUsername();
        Assert.assertTrue(username.contains("Hi"));

        context.addScreenshot(screenshots.takeScreenshot("Login"));

    }

    @And("Logo should be displayed correctly")
    public void logo_Should_Be_Displayed_Correctly() {

        String logo = home.verifyingLogo();
        Assert.assertTrue(logo.contains("astrazeneca-logo-2.png"));
    }

    @When("i Logged into PAP Application using BA as a user")
    public void iLoggedIntoPAPApplicationUsingBAAsAUser() {

        login = new LoginPage(context.getPage());

        login.entering_BA_Username(context.getProperties().getProperty("BAUsername"));
        login.entering_BA_Password(context.getProperties().getProperty("BAPassword"));
        context.addScreenshot(screenshots.takeScreenshot("BA Login"));

        home = login.clicking_On_Login();

        home.clickingOnLogout();

    }

    @And("I navigate to login to with the Henry Williams user")
    public void iNavigateToLoginToWithTheHenryWilliamsUser() {

        login.entering_HCP_Username();
        login.entering_HCP_Password();
        context.addScreenshot(screenshots.takeScreenshot("HCP Login"));
        login.clicking_On_Login();

    }

    @Then("all the users should be navigated inside AZ Company Portal")
    public void allTheUsersShouldBeNavigatedInsideAZCompanyPortal() {

    home.verifyingLogo();
    }
}
