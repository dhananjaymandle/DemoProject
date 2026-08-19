package resources;

public enum ResourceUrls {

    ADD_LOCATION("/maps/api/place/add/json"),
    GET_LOCATION("/maps/api/place/get/json"),
    DELETE_LOCATION("/maps/api/place/delete/json");

    String resource;

    ResourceUrls(String resource) {
        this.resource = resource;
    }

    public String getResource(){
        return resource;
    }
}
