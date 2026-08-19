package resources;

import Utility.Utils;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

public class RequestSpecs {

    static FileOutputStream file;

    static {
        try {
            file = new FileOutputStream("log.txt");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    static PrintStream stream = new PrintStream(file);

    public RequestSpecs() throws FileNotFoundException {
    }

    public static RequestSpecification locationApiSpec() throws IOException {
        RequestSpecification spec = new RequestSpecBuilder()
                .setBaseUri(Utils.getProperty("baseUri"))
                .setContentType(ContentType.JSON)
                .addQueryParam("key","qaclick123")
                .addFilter(RequestLoggingFilter.logRequestTo(stream))
                .addFilter(ResponseLoggingFilter.logResponseTo(stream))
                .build();
        return spec;
    }

}
