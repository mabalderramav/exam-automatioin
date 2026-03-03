package com.automation.core.v2.api.bootstrap.client;

import com.automation.core.v2.api.model.ApiRequest;
import com.automation.core.v2.api.model.ApiResponse;
import com.automation.core.v2.api.model.BasicAuthentication;

/**
 * RequestManager interface defines methods for performing HTTP requests (GET, POST, PUT, DELETE)
 * with support for basic authentication and various request configurations.
 */
public interface RequestManager {
    /**
     * Performs a GET request to the specified endpoint.
     *
     * @param apiRequest the API request containing headers, parameters, and body.
     * @param endpoint   the endpoint to which the request is sent.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse get(final ApiRequest apiRequest, final String endpoint);

    /**
     * Performs a GET request with basic authentication to the specified endpoint.
     *
     * @param apiRequest          the API request containing headers, parameters, and body.
     * @param endpoint            the endpoint to which the request is sent.
     * @param basicAuthentication the basic authentication credentials.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse getBasicAuthentication(final ApiRequest apiRequest,
                                              final String endpoint,
                                              final BasicAuthentication basicAuthentication);


    /**
     * Performs a POST request with basic authentication to the specified endpoint.
     *
     * @param apiRequest          the API request containing headers, parameters, and body.
     * @param endpoint            the endpoint to which the request is sent.
     * @param basicAuthentication the basic authentication credentials.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse postBasicAuthentication(final ApiRequest apiRequest,
                                               final String endpoint,
                                               final BasicAuthentication basicAuthentication);

    /**
     * Performs a POST request with form data and basic authentication to the specified endpoint.
     *
     * @param apiRequest          the API request containing headers, parameters, and body.
     * @param endpoint            the endpoint to which the request is sent.
     * @param basicAuthentication the basic authentication credentials.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse postFormDataBasicAuthentication(final ApiRequest apiRequest,
                                                       final String endpoint,
                                                       final BasicAuthentication basicAuthentication);

    /**
     * Performs a POST request with form parameters and basic authentication to the specified endpoint.
     *
     * @param apiRequest          the API request containing headers, parameters, and body.
     * @param endpoint            the endpoint to which the request is sent.
     * @param basicAuthentication the basic authentication credentials.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse postFormParamsBasicAuthentication(final ApiRequest apiRequest,
                                                         final String endpoint,
                                                         final BasicAuthentication basicAuthentication);

    /**
     * Performs a POST request to the specified endpoint.
     *
     * @param apiRequest the API request containing headers, parameters, and body.
     * @param endpoint   the endpoint to which the request is sent.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse post(final ApiRequest apiRequest, final String endpoint);

    /**
     * Performs a PUT request with basic authentication to the specified endpoint.
     *
     * @param apiRequest          the API request containing headers, parameters, and body.
     * @param endpoint            the endpoint to which the request is sent.
     * @param basicAuthentication the basic authentication credentials.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse putBasicAuthentication(final ApiRequest apiRequest,
                                              final String endpoint,
                                              final BasicAuthentication basicAuthentication);

    /**
     * Performs a PUT request with form data and basic authentication to the specified endpoint.
     *
     * @param apiRequest          the API request containing headers, parameters, and body.
     * @param endpoint            the endpoint to which the request is sent.
     * @param basicAuthentication the basic authentication credentials.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse putFormDataBasicAuthentication(final ApiRequest apiRequest,
                                                      final String endpoint,
                                                      final BasicAuthentication basicAuthentication);

    /**
     * Performs a PUT request to the specified endpoint.
     *
     * @param apiRequest the API request containing headers, parameters, and body.
     * @param endpoint   the endpoint to which the request is sent.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse put(final ApiRequest apiRequest, final String endpoint);

    /**
     * Performs a DELETE request with basic authentication to the specified endpoint.
     *
     * @param apiRequest          the API request containing headers, parameters, and body.
     * @param endpoint            the endpoint to which the request is sent.
     * @param basicAuthentication the basic authentication credentials.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse deleteBasicAuthentication(final ApiRequest apiRequest,
                                                 final String endpoint,
                                                 final BasicAuthentication basicAuthentication);


    /**
     * Performs a DELETE request to the specified endpoint.
     *
     * @param apiRequest the API request containing headers, parameters, and body.
     * @param endpoint   the endpoint to which the request is sent.
     * @return ApiResponse containing the status code and response body.
     */
    public ApiResponse delete(final ApiRequest apiRequest, final String endpoint);
}
