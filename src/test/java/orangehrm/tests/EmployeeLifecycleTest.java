package orangehrm.tests;

import orangehrm.api.EmployeeApi;
import orangehrm.base.BaseTest;
import orangehrm.models.EmployeeData;
import orangehrm.pages.DashboardPage;
import orangehrm.pages.EmployeePage;
import orangehrm.pages.LoginPage;
import orangehrm.pages.PIMPage;
import orangehrm.utils.ConfigReader;
import orangehrm.utils.JsonDataReader;

import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

public class EmployeeLifecycleTest extends BaseTest {

    @Test
    public void employeeLifecycleTest() throws Exception {

    	// Read test data

        EmployeeData employee =
                JsonDataReader.getEmployeeData();

        // Login

        LoginPage loginPage =
                new LoginPage(driver);

        DashboardPage dashboardPage =
                loginPage.login(
                        ConfigReader.getProperty("username"),
                        ConfigReader.getProperty("password")
                );

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard should be displayed after successful login"
        );

        // Add Employee

        PIMPage pimPage =
                new PIMPage(driver);

        pimPage.openPIM();

        pimPage.clickAddEmployee();

        String filePath = System.getProperty("user.dir")
                + employee.getProfilePicture();

        pimPage.addEmployee(
                employee.getFirstName(),
                employee.getLastName(),
           
                filePath
        );
        String empId=pimPage.getEmployeeId();

        //  Search Employee

        EmployeePage employeePage =
                new EmployeePage(driver);

        employeePage.openEmployeeList();

        employeePage.searchEmployee(empId);

        Assert.assertTrue(employeePage.employeeExists(),
                "New employee should be visible in Employee List"
        );

        // API validation

        EmployeeApi employeeApi =
                new EmployeeApi();

        Response createResponse =
                employeeApi.createEmployee(
                        employee.getFirstName(),
                        employee.getLastName(),
                        empId
                );

        Assert.assertEquals(
                createResponse.statusCode(),
                201,
                "Employee API creation should return HTTP 201"
        );

        int apiEmployeeId =
                createResponse.jsonPath()
                        .getInt("id");

        Assert.assertEquals(
                createResponse.jsonPath()
                        .getString("firstName"),
                employee.getFirstName(),
                "API first name should match UI test data"
        );

        Assert.assertEquals(
                createResponse.jsonPath()
                        .getString("lastName"),
                employee.getLastName(),
                "API last name should match UI test data"
        );

        //delete the employee
        employeePage.deleteEmployee();
        employeePage.yesDelete();
        employeePage.noRecordsFound();
        
        //validate the response
        Response deleteResponse =
                employeeApi.deleteEmployee(apiEmployeeId);

        Assert.assertEquals(
                deleteResponse.statusCode(),
                200,
                "Employee API delete should return HTTP 200");
        
        // Logout
        employeePage.clickOnProfile();
        employeePage.logOut();
        loginPage.loginVisisble();

    }
}