package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest{
    public WebDriver driver;

    public void setup(){

        WebDriverManager.chromedriver().setup();

        //Run Chrome in headless mode

        ChromeOptions options = new ChromeOptions();
        
        // Linux / Codespaces stable options
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");

        options.setBinary("/usr/bin/chromium-browser");
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.get("https://www.sausedemo.com/");

    }
    public void tearDown(){
        driver.quit();
    }
}
