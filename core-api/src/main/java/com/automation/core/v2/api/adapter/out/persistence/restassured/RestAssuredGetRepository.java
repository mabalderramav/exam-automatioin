package com.automation.core.v2.api.adapter.out.persistence.restassured;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.automation.core.v2.api.aplication.port.out.persistence.GetRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Implementation of GetRepository using RestAssured for sending GET requests.
 * This class provides methods to send GET requests to a web service endpoint,
 * with or without basic authentication.
 */
public class RestAssuredGetRepository implements GetRepository {
    private Response response;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse get(final ApiRequest apiRequest, final String endpoint) {
        response = RestAssured
                .given()
                .relaxedHTTPSValidation()
                .when()
                .headers(apiRequest.headers())
                .queryParams(apiRequest.params())
                .body(apiRequest.body())
                .get(endpoint);
        return new ApiResponse(response.statusCode(), response.body().asString());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse getBasicAuthentication(final ApiRequest apiRequest,
                                              final String endpoint,
                                              final BasicAuthentication basicAuthentication) {
        response = RestAssured
                .given()
                .auth()
                .preemptive()
                .basic(basicAuthentication.username(), basicAuthentication.password())
                .relaxedHTTPSValidation()
                .when()
                .headers(apiRequest.headers())
                .queryParams(apiRequest.params())
                .body(apiRequest.body())
                .get(endpoint);
        return new ApiResponse(response.statusCode(), response.body().asString());
    }
}
