package com.automation.core.v2.api.aplication.service.put;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.put.PutUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.PutRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;

/**
 * Service implementation for sending PUT requests.
 */
@RequiredArgsConstructor
public class PutService implements PutUseCase {
    private final PutRepository putRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse put(final ApiRequest apiRequest, final String endpoint) {
        return putRepository.put(apiRequest, endpoint);
    }
}
