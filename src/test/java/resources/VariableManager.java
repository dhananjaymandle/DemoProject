package resources;

public class VariableManager {

    static String placeId;

    public static String getPlaceId() {
        return placeId;
    }

    public static void setPlaceId(String placeId) {
        VariableManager.placeId = placeId;
    }
}
