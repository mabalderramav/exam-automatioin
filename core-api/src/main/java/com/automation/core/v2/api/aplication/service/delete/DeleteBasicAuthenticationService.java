package com.automation.core.v2.api.aplication.service.delete;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.delete.DeleteBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.DeleteRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Service for deleting basic authentication.
 */
@RequiredArgsConstructor
public class DeleteBasicAuthenticationService implements DeleteBasicAuthenticationUseCase {
    private final DeleteRepository deleteRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse deleteBasicAuthentication(final ApiRequest apiRequest,
                                                 final String endpoint,
                                                 final BasicAuthentication basicAuthentication) {
        return deleteRepository.deleteBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }
}
