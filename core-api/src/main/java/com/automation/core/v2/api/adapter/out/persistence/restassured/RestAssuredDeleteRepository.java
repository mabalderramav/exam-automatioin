package com.automation.core.v2.api.adapter.out.persistence.restassured;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.automation.core.v2.api.aplication.port.out.persistence.DeleteRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Implementation of DeleteRepository using RestAssured for sending DELETE requests.
 */
public class RestAssuredDeleteRepository implements DeleteRepository {
    private Response response;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse delete(final ApiRequest apiRequest, final String endpoint) {
        response = RestAssured
                .given()
                .relaxedHTTPSValidation()
                .when()
                .headers(apiRequest.headers())
                .queryParams(apiRequest.params())
                .delete(endpoint);
        return new ApiResponse(response.statusCode(), response.body().asString());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse deleteBasicAuthentication(final ApiRequest apiRequest,
                                                 final String endpoint,
                                                 final BasicAuthentication basicAuthentication) {
        response = RestAssured
                .given()
                .relaxedHTTPSValidation()
                .auth()
                .preemptive()
                .basic(basicAuthentication.username(), basicAuthentication.password())
                .when()
                .headers(apiRequest.headers())
                .queryParams(apiRequest.params())
                .delete(endpoint);
        return new ApiResponse(response.statusCode(), response.body().asString());
    }
}
