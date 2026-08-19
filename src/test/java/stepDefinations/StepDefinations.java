package stepDefinations;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;
import resources.Payloads;
import resources.RequestSpecs;
import resources.ResourceUrls;
import resources.VariableManager;

import java.io.IOException;
import static io.restassured.RestAssured.given;

public class StepDefinations {

    RequestSpecification request;
    Response response;

    @Given("payload with {string} {string} for ADD_LOCATION api")
    public void payload_with_for_add_location_api(String name, String address)throws IOException {
       request = given().spec(RequestSpecs.locationApiSpec())
               .body(Payloads.addLocation(name, address));
    }
    @When("call {string} api using {string} method")
    public void call_api_using_method(String resource, String method) {

        if(method.equalsIgnoreCase("POST")){
            response = request.when().post(ResourceUrls.valueOf(resource).getResource());
        } else if (method.equalsIgnoreCase("GET")) {
            response = request.when().get(ResourceUrls.valueOf(resource).getResource());
        } else if (method.equalsIgnoreCase("DELETE")) {
            response = request.when().delete(ResourceUrls.valueOf(resource).getResource());
        } else if (method.equalsIgnoreCase("PUT")) {
            response = request.when().put(ResourceUrls.valueOf(resource).getResource());
        }

    }
    @Then("status code is {int}")
    public void status_code_is(Integer statusCode) {

        if (statusCode == 200) {
            Assert.assertEquals(200, response.getStatusCode());
        }
    }

    @Then("store PLACE_ID")
    public void store_place_id() {
        String placeId = response.jsonPath().get("place_id");
        VariableManager.setPlaceId(placeId);
    }

    @Given("payload for GET_LOCATION api")
    public void payload_for_get_location_api() throws IOException {
        request = given()
                .spec(RequestSpecs.locationApiSpec()
                        .queryParam("place_id",VariableManager.getPlaceId()));
    }

    @Given("payload for DELETE_LOCATION api")
    public void payload_for_delete_location_api() throws IOException {
        request = given()
                .spec(RequestSpecs.locationApiSpec())
                .body(Payloads.deleteLocation());
    }

}
