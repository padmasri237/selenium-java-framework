package tests;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;

public class EndToEndTest extends BaseTest{

    @Test
    public void LoginTest(){

        EndToEndTest test = new EndToEndTest();
        test.setup();

        LoginPage login = new LoginPage(test.driver);

        login.login("standard_user", "secret_sauce");

        System.out.println("Login Successful");

        test.tearDown();
    }
    
}
