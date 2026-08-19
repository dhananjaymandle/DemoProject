package stepDefinations;

import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks {

    @Before("@DeleteLocation")
    public void addLocation() throws IOException {
        StepDefinations steps = new StepDefinations();

        steps.payload_with_for_add_location_api("Sudhir","Pwerane");
        steps.call_api_using_method("ADD_LOCATION", "POST");
        steps.store_place_id();
    }

}
