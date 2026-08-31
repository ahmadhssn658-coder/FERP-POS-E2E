package FERP.apis;

import FERP.utils.dataReader.PropertyReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class Builder {
    private static final String BASE_URL = PropertyReader.getProperty("baseURLapi");

    // دالة بسيطة لبناء الطلبات بدون أي تعقيدات أو توكن
    public static RequestSpecification getJsonSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(ContentType.JSON) // الاعتماد على JSON كمعيار أساسي
                .build();
    }
}