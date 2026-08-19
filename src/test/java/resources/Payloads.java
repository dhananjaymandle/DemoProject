package resources;

import models.RequestAddLocation;
import models.RequestAddLocationLocation;
import stepDefinations.StepDefinations;

import java.util.ArrayList;
import java.util.List;

public class Payloads {

    public static RequestAddLocation addLocation(String name, String address){

        RequestAddLocation request = new RequestAddLocation();
        RequestAddLocationLocation location = new RequestAddLocationLocation();
        location.setLat(-38.383494);
        location.setLng(33.427362);
        request.setLocation(location);
        request.setAccuracy(50);
        request.setName(name);
        request.setPhone_number("(+91) 983 893 3937");
        request.setAddress(address);
        List<String> types = new ArrayList<>();
        types.add("shoe park");
        types.add("shop");
        request.setWebsite("http://google.com");
        request.setLanguage("Marathi");

        return request;
    }

    public static String deleteLocation(){

        String deleteLocationPayload = "{\n" +
                "    \"place_id\":\""+VariableManager.getPlaceId()+"\"\n" +
                "}\n";

        return deleteLocationPayload;
    }

}
