package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;
    
    public LoginPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );
    }

    private By username =
            By.name("username");

    private By password =
            By.name("password");

    private By loginButton =
            By.xpath("//button[@type='submit']");
    
    private By loginVisible=
    		By.xpath("//h5[text()='Login']");

    

    public DashboardPage login(
            String user,
            String pass) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        username
                )
        ).sendKeys(user);

        driver.findElement(password)
                .sendKeys(pass);

        driver.findElement(loginButton)
                .click();

        return new DashboardPage(driver);
    }
    
    public boolean loginVisisble() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                		loginVisible
                )
        ).isDisplayed();
    }
}