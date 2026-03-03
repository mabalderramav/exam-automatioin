package com.automation.core.v2.api.aplication.service.put;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.put.PutBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.PutRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Service implementation for sending PUT requests with basic authentication.
 */
@RequiredArgsConstructor
public class PutBasicAuthenticationService implements PutBasicAuthenticationUseCase {
    private final PutRepository putRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse putBasicAuthentication(final ApiRequest apiRequest,
                                              final String endpoint,
                                              final BasicAuthentication basicAuthentication) {
        return putRepository.putBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }
}
