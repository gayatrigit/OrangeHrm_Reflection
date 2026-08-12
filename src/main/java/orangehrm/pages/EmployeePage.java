package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EmployeePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By employeeList =
            By.xpath("//a[text()='Employee List']");

    private By employeeIdSearch =
            By.xpath(
                "//label[text()='Employee Id']" +
                "/parent::div/following-sibling::div//input"
            );

    private By searchButton =
            By.xpath("//button[@type='submit']");

    private By employeeRecord =
            By.xpath(
                "(//div[@role='row'])[last()]"
            );

    private By editButton =
            By.xpath(
                "//button[contains(@class,'oxd-icon-button')]"
            );

    private By jobTitle =
            By.xpath(
                "//label[text()='Job Title']" +
                "/parent::div/following-sibling::div"
            );

    private By saveButton =
            By.xpath("//button[@type='submit']");
    
    private By deleteButton=
    		By.xpath("//button[@type='button']/i[@class='oxd-icon bi-trash']");
    
    private By yesDeleteButton = By.xpath("//button[normalize-space()='Yes, Delete']");
    
    private By dialog = By.cssSelector(".oxd-dialog-container-default");
    
    private By noRecordFound= By.xpath("//span[text()='No Records Found']");
    
    private By ProfileButton= By.xpath("//img[@alt='profile picture']");
    
    private By logoutButton= By.xpath("//a[text()='Logout']");

    public EmployeePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );
    }

    public void openEmployeeList() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        employeeList
                )
        ).click();
    }

    public void searchEmployee(String id) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        employeeIdSearch
                )
        ).sendKeys(id);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                		searchButton
                )
        ).click();
    }
    

    public boolean employeeExists() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        employeeRecord
                )
        ).isDisplayed();
    }
    
    public void deleteEmployee() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                		deleteButton
                )
        ).click();
    }
    
    public void yesDelete() {

    	 wait.until(ExpectedConditions.elementToBeClickable(yesDeleteButton))
         .click();
    	 wait.until(ExpectedConditions.invisibilityOfElementLocated(dialog));
    }
    
    public boolean noRecordsFound() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                		noRecordFound
                )
        ).isDisplayed();
    }
    
    public void clickOnProfile() {

        driver.findElement(ProfileButton).click();
    }
    
    public void logOut() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                		logoutButton
                )
        ).click();
    }
}