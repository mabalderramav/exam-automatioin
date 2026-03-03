package com.automation.core.v2.api.aplication.port.in.post;

import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Interface for sending POST requests with basic authentication.
 * This interface defines the method to send a POST request while ensuring that the request is authenticated
 * using basic authentication.
 */
public interface PostBasicAuthenticationUseCase {
    /**
     * Sends POST request with basic authentication.
     *
     * @param apiRequest          request object.
     * @param endpoint            webservice endpoint.
     * @param basicAuthentication basic authentication.
     * @return response data.
     */
    ApiResponse postBasicAuthentication(final ApiRequest apiRequest,
                                        final String endpoint,
                                        final BasicAuthentication basicAuthentication);
}
