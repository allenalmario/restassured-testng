package endpoints;

public class ApiResources {

    private ApiResources() {
        // prevent instantiation
    }

    public static final String POST_USER = "/user";

    // method to format endpoints with path variables
    public static String format(String endpoint, Object... args) {
        return String.format(endpoint.replaceAll(("\\{[^}]+"), "%s"), args);
    }

}
