package com.automation.core.v2.api.aplication.port.in.get;

import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;

/**
 * Use case for sending GET requests.
 */
public interface GetUseCase {
    /**
     * Sends a GET request.
     *
     * @param apiRequest request object.
     * @param endpoint   webservice endpoint.
     * @return response data.
     */
    ApiResponse get(final ApiRequest apiRequest, final String endpoint);
}
