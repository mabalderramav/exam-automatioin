package com.automation.core.v2.api.aplication.service.get;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.get.GetBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.GetRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Service implementation for handling GET requests with basic authentication.
 */
@RequiredArgsConstructor
public class GetBasicAuthenticationService implements GetBasicAuthenticationUseCase {
    private final GetRepository getRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse getBasicAuthentication(final ApiRequest apiRequest,
                                              final String endpoint,
                                              final BasicAuthentication basicAuthentication) {
        return getRepository.getBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }
}
