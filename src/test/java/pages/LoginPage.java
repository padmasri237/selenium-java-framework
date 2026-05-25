package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage{
    WebDriver driver;

    //Creating constructor
    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    //Locators
    @FindBy(id="user-name")
    WebElement username;

    @FindBy(id="password")
    WebElement password;
    
    @FindBy(id="login-button")
    WebElement loginButton;

    //Methods
    public void enterUsername(String name){
        username.sendKeys(name);
    }
    public void enterPasword(String passd){
        password.sendKeys(passd);

    }
    public void clickLoginButton(){
        loginButton.click();
    }

    //Reusable Login mehtod
    public void login(String name, String password ){
        enterUsername(name);
        enterPasword(password);
        clickLoginButton();
    }



}