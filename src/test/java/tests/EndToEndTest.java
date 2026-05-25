package tests;
import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import base.BaseTest;
import pages.LoginPage;

public class EndToEndTest extends BaseTest{

    @Test
    @Description("Verify Login Functionality")

    public void LoginTest(){

        setup();

        performLogin();

        tearDown();
    }

    @Step("Perform login using valid credentials")
    public void performLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        System.out.println("Login Successful");
    }
    
}
