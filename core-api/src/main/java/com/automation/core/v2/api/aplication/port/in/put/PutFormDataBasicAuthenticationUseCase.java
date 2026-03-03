package com.automation.core.v2.api.aplication.port.in.put;

import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Use case for sending PUT requests with form data and basic authentication.
 */
public interface PutFormDataBasicAuthenticationUseCase {
    /**
     * Sends PUT request with form data and basic authentication.
     *
     * @param apiRequest          request object.
     * @param endpoint            webservice endpoint.
     * @param basicAuthentication basic authentication.
     * @return response data.
     */
    ApiResponse putFormDataBasicAuthentication(final ApiRequest apiRequest,
                                               final String endpoint,
                                               final BasicAuthentication basicAuthentication);
}
