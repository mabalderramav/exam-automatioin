package com.automation.core.v2.api.bootstrap.client;

import com.automation.core.v2.api.adapter.in.rest.delete.DeleteBasicAuthenticationController;
import com.automation.core.v2.api.adapter.in.rest.delete.DeleteController;
import com.automation.core.v2.api.adapter.in.rest.get.GetBasicAuthenticationController;
import com.automation.core.v2.api.adapter.in.rest.get.GetController;
import com.automation.core.v2.api.adapter.in.rest.post.PostBasicAuthenticationController;
import com.automation.core.v2.api.adapter.in.rest.post.PostController;
import com.automation.core.v2.api.adapter.in.rest.post.PostFormDataBasicAuthenticationController;
import com.automation.core.v2.api.adapter.in.rest.post.PostFormParamsBasicAuthenticationController;
import com.automation.core.v2.api.adapter.in.rest.put.PutBasicAuthenticationController;
import com.automation.core.v2.api.adapter.in.rest.put.PutController;
import com.automation.core.v2.api.adapter.in.rest.put.PutFormDataBasicAuthenticationController;
import com.automation.core.v2.api.adapter.out.persistence.restassured.RestAssuredDeleteRepository;
import com.automation.core.v2.api.adapter.out.persistence.restassured.RestAssuredGetRepository;
import com.automation.core.v2.api.adapter.out.persistence.restassured.RestAssuredPostRepository;
import com.automation.core.v2.api.adapter.out.persistence.restassured.RestAssuredPutRepository;
import com.automation.core.v2.api.aplication.port.in.delete.DeleteBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.in.delete.DeleteUseCase;
import com.automation.core.v2.api.aplication.port.in.get.GetBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.in.get.GetUseCase;
import com.automation.core.v2.api.aplication.port.in.post.PostBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.in.post.PostFormDataBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.in.post.PostFormParamsBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.in.post.PostUseCase;
import com.automation.core.v2.api.aplication.port.in.put.PutBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.in.put.PutFormDataBasicAuthenticationUseCase;
import com.automation.core.v2.api.aplication.port.in.put.PutUseCase;
import com.automation.core.v2.api.aplication.port.out.persistence.DeleteRepository;
import com.automation.core.v2.api.aplication.port.out.persistence.GetRepository;
import com.automation.core.v2.api.aplication.port.out.persistence.PostRepository;
import com.automation.core.v2.api.aplication.port.out.persistence.PutRepository;
import com.automation.core.v2.api.aplication.service.delete.DeleteBasicAuthenticationService;
import com.automation.core.v2.api.aplication.service.delete.DeleteService;
import com.automation.core.v2.api.aplication.service.get.GetBasicAuthenticationService;
import com.automation.core.v2.api.aplication.service.get.GetService;
import com.automation.core.v2.api.aplication.service.post.PostBasicAuthenticationService;
import com.automation.core.v2.api.aplication.service.post.PostFormDataBasicAuthenticationService;
import com.automation.core.v2.api.aplication.service.post.PostFormParamsBasicAuthenticationService;
import com.automation.core.v2.api.aplication.service.post.PostService;
import com.automation.core.v2.api.aplication.service.put.PutBasicAuthenticationService;
import com.automation.core.v2.api.aplication.service.put.PutFormDataBasicAuthenticationService;
import com.automation.core.v2.api.aplication.service.put.PutService;
import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

import java.util.Objects;

/**
 * RestAssuredRequestManager is a singleton class that implements the RequestManager interface.
 * It provides methods to perform HTTP requests (GET, POST, PUT, DELETE) using the RestAssured library.
 * This class is responsible for managing API requests and responses, including support for basic authentication.
 */
public class RestAssuredRequestManager implements RequestManager {
    private static RestAssuredRequestManager instance;
    private final DeleteRepository deleteRepository;
    private final GetRepository getRepository;
    private final PostRepository postRepository;
    private final PutRepository putRepository;

    /**
     * Private constructor to prevent instantiation.
     * Initializes the repositories for handling API requests.
     */
    private RestAssuredRequestManager() {
        deleteRepository = new RestAssuredDeleteRepository();
        getRepository = new RestAssuredGetRepository();
        postRepository = new RestAssuredPostRepository();
        putRepository = new RestAssuredPutRepository();
    }

    /**
     * Returns the singleton instance of RequestManager.
     * If the instance is null, it creates a new instance.
     *
     * @return the singleton instance of RequestManager
     */
    public static synchronized RestAssuredRequestManager getInstance() {
        if (Objects.isNull(instance)) {
            instance = new RestAssuredRequestManager();
        }

        return instance;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse get(final ApiRequest apiRequest, final String endpoint) {
        GetUseCase getUseCase = new GetService(getRepository);
        GetController getController = new GetController(getUseCase);
        return getController.get(apiRequest, endpoint);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse getBasicAuthentication(final ApiRequest apiRequest,
                                              final String endpoint,
                                              final BasicAuthentication basicAuthentication) {
        GetBasicAuthenticationUseCase getBasicAuthenticationUseCase = new GetBasicAuthenticationService(getRepository);
        GetBasicAuthenticationController getBasicAuthenticationController =
                new GetBasicAuthenticationController(getBasicAuthenticationUseCase);
        return getBasicAuthenticationController.getBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse postBasicAuthentication(final ApiRequest apiRequest,
                                               final String endpoint,
                                               final BasicAuthentication basicAuthentication) {
        PostBasicAuthenticationUseCase postBasicAuthenticationUseCase =
                new PostBasicAuthenticationService(postRepository);
        PostBasicAuthenticationController postBasicAuthenticationController =
                new PostBasicAuthenticationController(postBasicAuthenticationUseCase);
        return postBasicAuthenticationController.postBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse postFormDataBasicAuthentication(final ApiRequest apiRequest,
                                                       final String endpoint,
                                                       final BasicAuthentication basicAuthentication) {
        PostFormDataBasicAuthenticationUseCase postFormDataBasicAuthenticationUseCase =
                new PostFormDataBasicAuthenticationService(postRepository);
        PostFormDataBasicAuthenticationController postFormDataBasicAuthenticationController =
                new PostFormDataBasicAuthenticationController(postFormDataBasicAuthenticationUseCase);
        return postFormDataBasicAuthenticationController
                .postFormDataBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse postFormParamsBasicAuthentication(final ApiRequest apiRequest,
                                                         final String endpoint,
                                                         final BasicAuthentication basicAuthentication) {
        PostFormParamsBasicAuthenticationUseCase postFormParamsBasicAuthenticationUseCase =
                new PostFormParamsBasicAuthenticationService(postRepository);
        PostFormParamsBasicAuthenticationController postFormParamsBasicAuthenticationController =
                new PostFormParamsBasicAuthenticationController(postFormParamsBasicAuthenticationUseCase);
        return postFormParamsBasicAuthenticationController
                .postFormParamsBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse post(final ApiRequest apiRequest, final String endpoint) {
        PostUseCase postUseCase = new PostService(postRepository);
        PostController postController = new PostController(postUseCase);
        return postController.post(apiRequest, endpoint);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse putBasicAuthentication(final ApiRequest apiRequest,
                                              final String endpoint,
                                              final BasicAuthentication basicAuthentication) {
        PutBasicAuthenticationUseCase putBasicAuthenticationUseCase = new PutBasicAuthenticationService(putRepository);
        PutBasicAuthenticationController putBasicAuthenticationController =
                new PutBasicAuthenticationController(putBasicAuthenticationUseCase);
        return putBasicAuthenticationController
                .putBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse putFormDataBasicAuthentication(final ApiRequest apiRequest,
                                                      final String endpoint,
                                                      final BasicAuthentication basicAuthentication) {
        PutFormDataBasicAuthenticationUseCase putFormDataBasicAuthenticationUseCase =
                new PutFormDataBasicAuthenticationService(putRepository);
        PutFormDataBasicAuthenticationController putFormDataBasicAuthenticationController =
                new PutFormDataBasicAuthenticationController(putFormDataBasicAuthenticationUseCase);
        return putFormDataBasicAuthenticationController
                .putFormDataBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse put(final ApiRequest apiRequest, final String endpoint) {
        PutUseCase putUseCase = new PutService(putRepository);
        PutController putController = new PutController(putUseCase);
        return putController.put(apiRequest, endpoint);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse deleteBasicAuthentication(final ApiRequest apiRequest,
                                                 final String endpoint,
                                                 final BasicAuthentication basicAuthentication) {
        DeleteBasicAuthenticationUseCase deleteBasicAuthenticationUseCase =
                new DeleteBasicAuthenticationService(deleteRepository);
        DeleteBasicAuthenticationController deleteBasicAuthenticationController =
                new DeleteBasicAuthenticationController(deleteBasicAuthenticationUseCase);
        return deleteBasicAuthenticationController
                .deleteBasicAuthentication(apiRequest, endpoint, basicAuthentication);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ApiResponse delete(final ApiRequest apiRequest, final String endpoint) {
        DeleteUseCase deleteUseCase = new DeleteService(deleteRepository);
        DeleteController deleteController = new DeleteController(deleteUseCase);
        return deleteController.delete(apiRequest, endpoint);
    }
}
