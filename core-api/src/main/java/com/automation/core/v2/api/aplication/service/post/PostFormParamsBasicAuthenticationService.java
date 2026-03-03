package com.automation.core.v2.api.aplication.service.post;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.post.PostFormParamsBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.PostRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * Service for sending POST requests with form parameters and basic authentication.
 * This service implements the {@link PostFormParamsBasicAuthenticationUseCase} interface
 * to handle the logic of sending a POST request with form parameters and basic authentication.
 */
@RequiredArgsConstructor
public class PostFormParamsBasicAuthenticationService implements PostFormParamsBasicAuthenticationUseCase {
    private final PostRepository postRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse postFormParamsBasicAuthentication(final ApiRequest apiRequest,
                                                         final String endpoint,
                                                         final BasicAuthentication basicAuthentication) {
        return postRepository.postFormParamsBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }
}
