package com.automation.core.v2.api.aplication.service.delete;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.delete.DeleteUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.DeleteRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;

/**
 * Service for deleting resources.
 */
@RequiredArgsConstructor
public class DeleteService implements DeleteUseCase {
    private final DeleteRepository deleteRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse delete(final ApiRequest apiRequest, final String endpoint) {
        return deleteRepository.delete(apiRequest, endpoint);
    }
}
