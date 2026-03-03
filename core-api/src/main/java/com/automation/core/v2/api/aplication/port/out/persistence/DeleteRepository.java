package com.automation.core.v2.api.aplication.port.out.persistence;

import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Repository interface for sending DELETE requests.
 */
public interface DeleteRepository {
    /**
     * Sends DELETE request.
     *
     * @param apiRequest request object.
     * @param endpoint   webservice endpoint.
     * @return response data.
     */
    ApiResponse delete(final ApiRequest apiRequest, final String endpoint);

    /**
     * Sends DELETE request with basic authentication.
     *
     * @param apiRequest          request object.
     * @param endpoint            webservice endpoint.
     * @param basicAuthentication basic authentication credentials.
     * @return response data.
     */
    ApiResponse deleteBasicAuthentication(final ApiRequest apiRequest,
                                          final String endpoint,
                                          final BasicAuthentication basicAuthentication);
}
