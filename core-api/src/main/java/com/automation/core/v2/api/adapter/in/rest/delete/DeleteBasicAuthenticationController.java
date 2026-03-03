package com.automation.core.v2.api.adapter.in.rest.delete;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.delete.DeleteBasicAuthenticationUseCase;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Controller for handling DELETE requests with basic authentication.
 * This class uses a use case to process the request and return an API response.
 */
@RequiredArgsConstructor
public class DeleteBasicAuthenticationController {
    private final DeleteBasicAuthenticationUseCase deleteBasicAuthenticationUseCase;

    /**
     * Handles a DELETE request with basic authentication.
     *
     * @param apiRequest          the API request containing headers, parameters, and body
     * @param endpoint            the endpoint to which the request is sent
     * @param basicAuthentication the basic authentication credentials
     * @return ApiResponse containing the status code and response body
     */
    public ApiResponse deleteBasicAuthentication(final ApiRequest apiRequest,
                                                 final String endpoint,
                                                 final BasicAuthentication basicAuthentication) {
        return deleteBasicAuthenticationUseCase.deleteBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }
}
