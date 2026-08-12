package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PIMPage {

    private WebDriver driver;
    private WebDriverWait wait;
    Actions actions;

    private By pimMenu =
            By.xpath("//span[text()='PIM']");

    private By addEmployee =
            By.xpath("//a[text()='Add Employee']");

    private By firstName =
            By.name("firstName");

    private By lastName =
            By.name("lastName");

    private By employeeId =
            By.xpath(
                "//label[text()='Employee Id']" +
                "/parent::div/following-sibling::div//input"
            );

    private By saveButton =
            By.xpath("//button[@type='submit']");

    private By profilePicture =
            By.xpath("//input[@type='file']");

    public PIMPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );
        actions = new Actions(driver);
    }

    public void openPIM() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        pimMenu
                )
        ).click();
    }

    public void clickAddEmployee() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        addEmployee
                )
        ).click();
    }

    public void addEmployee(String first,String last,String picture) 
    {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        firstName
                )
        ).sendKeys(first);

        driver.findElement(lastName)
                .sendKeys(last);
       
        
      
        
        if (picture != null && !picture.isEmpty()) {

            driver.findElement(profilePicture)
                    .sendKeys(picture);
        }

        driver.findElement(saveButton)
                .click();
    }
    public String getEmployeeId()
    {
        return driver.findElement(employeeId).getAttribute("value");
    }
}
