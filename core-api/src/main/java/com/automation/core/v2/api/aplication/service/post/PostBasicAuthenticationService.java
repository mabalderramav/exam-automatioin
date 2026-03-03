package com.automation.core.v2.api.aplication.service.post;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.get.GetBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.in.post.PostBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.PostRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Service for sending POST requests with basic authentication.
 * This service implements the {@link GetBasicAuthenticationUseCase} interface
 * to handle the logic of sending a POST request with basic authentication.
 */
@RequiredArgsConstructor
public class PostBasicAuthenticationService implements PostBasicAuthenticationUseCase {
    private final PostRepository postRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse postBasicAuthentication(final ApiRequest apiRequest,
                                               final String endpoint,
                                               final BasicAuthentication basicAuthentication) {
        return postRepository.postBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }
}
