package com.automation.core.v2.api.aplication.port.in.put;

import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;

/**
 * Use case for sending PUT requests.
 */
public interface PutUseCase {
    /**
     * Sends PUT request.
     *
     * @param apiRequest request object.
     * @param endpoint   webservice endpoint.
     * @return response data.
     */
    ApiResponse put(final ApiRequest apiRequest, final String endpoint);
}
