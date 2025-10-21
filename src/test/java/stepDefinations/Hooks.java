package stepDefinations;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	
	public void beforeScenario() throws IOException {
		//Execute this code only when place_id is null
		//Write a code that will give you place_id
		
		StepDefination m = new StepDefination();
		
		if (StepDefination.place_id==null) {
			
		m.add_place_payload("babu", "kannada", "india");
		m.user_calls_add_p_lace_api_with_post_http_request("AddPlaceAPI", "POST");
		m.verify_place_id_created_maps_to_using("babu", "getPlaceAPI");
		
		}
		
		
		
	}
}
