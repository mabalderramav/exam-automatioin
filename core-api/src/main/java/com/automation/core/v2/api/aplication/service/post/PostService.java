package com.automation.core.v2.api.aplication.service.post;

import lombok.RequiredArgsConstructor;
import com.automation.core.v2.api.aplication.port.in.post.PostUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.PostRepository;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;

/**
 * Service for sending POST requests.
 * This service implements the {@link PostUseCase} interface
 * to handle the logic of sending a POST request.
 */
@RequiredArgsConstructor
public class PostService implements PostUseCase {
    private final PostRepository postRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse post(final ApiRequest apiRequest, final String endpoint) {
        return postRepository.post(apiRequest, endpoint);
    }
}
