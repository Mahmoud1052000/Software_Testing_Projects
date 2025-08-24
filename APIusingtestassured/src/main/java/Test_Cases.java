import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.Response;

public class Test_Cases {

    @Test
    public void validate_response_code() {
        given()
                .get("https://parabank.parasoft.com/parabank/services/bank/customers/12212")
                .then()
                .assertThat()
                .statusCode(200);
    }

     /* @Test
    public void testCase2() {
        Response responsebody = given().get("https://parabank.parasoft.com/parabank/services/bank/customers/12212");
        Assert.assertEquals(responsebody.statusCode(), 200);
    }

    @Test
    public void validateResponseData() {
        given()
                .get("https://parabank.parasoft.com/parabank/services/bank/customers/12212")
                .then()
                .assertThat()
                .body("customer.id", equalTo("12212")).and().assertThat().body("city", equalTo("Beverly Hills"));
    }
} */
@Test
public void validateResponseData() {
    given()
            .get("https://parabank.parasoft.com/parabank/services/bank/customers/12212")
            .then()
            .statusCode(200)
            .body("customer.id", equalTo("12212"))
            .body("customer.address.city", equalTo("Beverly Hills"));
}
@Test
public void validateResponseData2() {
    given()
            .get("https://parabank.parasoft.com/parabank/services/bank/customers/12212")
            .then()
            .statusCode(200)
            .body("customer.id", equalTo("12212"))
            .body("customer.address.city", equalTo("Beverly Hills"));
}
    @Test
    public void validateAllData() {
        given()
                .get("https://parabank.parasoft.com/parabank/services/bank/customers/12212")
                .then()
                .statusCode(200)
                .body("customer.id", equalTo("12212"))
                .body("customer.address.city", equalTo("Beverly Hills"))
                .body("customer.firstName", equalTo("John"))
                .body("customer.lastName", equalTo("Smith"))
                .body("customer.address.state", equalTo("CA"))
                .body("customer.address.zipCode", equalTo("90210"));
    }

@Test

public void Validateinvalidresponse() {
   String response = RestAssured.get("https://parabank.parasoft.com/parabank/services/bank/customers/12214").asString();
   Assert.assertEquals(response, "Could not find customer #12214");
}}