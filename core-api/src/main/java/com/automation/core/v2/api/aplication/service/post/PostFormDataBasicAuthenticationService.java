package com.automation.core.v2.api.aplication.service.post;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.post.PostFormDataBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.PostRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Service for sending POST requests with form data and basic authentication.
 * This service implements the {@link PostFormDataBasicAuthenticationUseCase} interface
 * to handle the logic of sending a POST request with form data and basic authentication.
 */
@RequiredArgsConstructor
public class PostFormDataBasicAuthenticationService implements PostFormDataBasicAuthenticationUseCase {
    private final PostRepository postRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse postFormDataBasicAuthentication(final ApiRequest apiRequest,
                                                       final String endpoint,
                                                       final BasicAuthentication basicAuthentication) {
        return postRepository.postFormDataBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }
}
