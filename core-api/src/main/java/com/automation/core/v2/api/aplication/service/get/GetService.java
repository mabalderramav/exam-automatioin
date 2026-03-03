package com.automation.core.v2.api.aplication.service.get;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.get.GetUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.GetRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;

/**
 * Service implementation for handling GET requests.
 */
@RequiredArgsConstructor
public class GetService implements GetUseCase {
    private final GetRepository getRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse get(final ApiRequest apiRequest, final String endpoint) {
        return getRepository.get(apiRequest, endpoint);
    }
}
