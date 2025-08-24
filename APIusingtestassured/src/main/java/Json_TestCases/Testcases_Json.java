package Json_TestCases;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class Testcases_Json {
    @Test
    public void testReqResUsers() {
        given()
                .get("https://reqres.in/api/users?page=2")
                .then()
                .statusCode(200)
                .body("data[0].email", equalTo("michael.lawson@reqres.in"));
    }

    //  Test للـ ParaBank API
    @Test
    public void testParabankCustomer() {
        given()
                .auth()
                .basic("john", "demo")
                .when()
                .get("https://parabank.parasoft.com/parabank/services/bank/customers/12212")
                .then()
                .statusCode(200)
                .body("customer.id", equalTo("12212").
    }
}
