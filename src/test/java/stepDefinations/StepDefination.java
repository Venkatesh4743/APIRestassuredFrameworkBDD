package stepDefinations;

import static io.restassured.RestAssured.given;

import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import static org.junit.Assert.*;

import java.io.IOException;

public class StepDefination extends Utils {
	
	RequestSpecification res;
	ResponseSpecification respec;
	Response response;
	static String place_id;
	
	TestDataBuild data = new TestDataBuild();
	
	 @Given("Add Place Payload {string} {string} {string}")
	 public void add_place_payload(String name, String language, String address) throws IOException{

	   res= given().spec(requestSpecification())
		 .body(data.addPlacePayLoad(name,language,address));
	}

	@When("user calls {string} with {string} http request")
	public void user_calls_add_p_lace_api_with_post_http_request(String resource,String method) {
		//constructor will be called with value Of resource which you pass
		APIResources resourceAPI = APIResources.valueOf(resource);

		System.out.println(resourceAPI.getResource());

		
		respec = new ResponseSpecBuilder().expectStatusCode(200)
				.expectContentType(ContentType.JSON).build();

		if(method.equalsIgnoreCase("POST")) {
		response = res.when()
					 .post(resourceAPI.getResource());
		}else if(method.equalsIgnoreCase("GET")) {
		response = res.when()
				 .get(resourceAPI.getResource());
		}			 
	}
	
	@Then("API call got success with status code {int}")
	public void api_call_got_success_with_status_code(Integer int1) {
	   
		assertEquals(response.getStatusCode(),200);
   		
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue,String Expectedvalue) {
	    
	    assertEquals(getJsonPath(response,keyValue), Expectedvalue);
	    
	}
	
	
	@Then("verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
		
		//Requestspec   
		
		 place_id=getJsonPath(response,"place_id");
		res= given().spec(requestSpecification()).queryParam("place_id",place_id);
		
		user_calls_add_p_lace_api_with_post_http_request(resource,"GET");
		 
		String actualName = getJsonPath(response, "name");
		
		assertEquals(actualName, expectedName);
	}

	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException{
		res=given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));
	
	
	}




}
