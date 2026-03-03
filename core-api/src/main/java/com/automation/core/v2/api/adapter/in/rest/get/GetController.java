package com.automation.core.v2.api.adapter.in.rest.get;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.get.GetUseCase;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;

/**
 * Controller for handling GET requests.
 * This class uses the GetUseCase to process incoming API requests and return responses.
 */
@RequiredArgsConstructor
public class GetController {
    private final GetUseCase getUseCase;

    /**
     * Handles a GET request.
     *
     * @param apiRequest the API request containing headers, parameters, and body.
     * @param endpoint   the web service endpoint to which the request is sent.
     * @return the API response containing status code and response body.
     */
    public ApiResponse get(final ApiRequest apiRequest, final String endpoint) {
        return getUseCase.get(apiRequest, endpoint);
    }
}
