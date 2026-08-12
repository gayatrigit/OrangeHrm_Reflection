package orangehrm.api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class EmployeeApi {

    private final String baseUrl =
            "https://jsonplaceholder.typicode.com";

    public Response createEmployee(
            String firstName,
            String lastName,
            String employeeId) {

        String requestBody =
                "{"
                + "\"firstName\":\"" + firstName + "\","
                + "\"lastName\":\"" + lastName + "\","
                + "\"employeeId\":\"" + employeeId + "\""
                + "}";

        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body(requestBody)
        .when()
                .post("/users");
    }

    public Response getEmployee(int id) {

        return given()
                .baseUri(baseUrl)
        .when()
                .get("/users/" + id);
    }

    public Response deleteEmployee(int id) {

        return given()
                .baseUri(baseUrl)
        .when()
                .delete("/users/" + id);
    }
}