package com.automation.core.v2.api.aplication.port.in.delete;


import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;

/**
 * Defines methods to send DELETE requests.
 */
public interface DeleteUseCase {
    /**
     * Sends DELETE request.
     *
     * @param apiRequest request object.
     * @param endpoint   webservice endpoint.
     * @return response data.
     */
    ApiResponse delete(final ApiRequest apiRequest, final String endpoint);
}
