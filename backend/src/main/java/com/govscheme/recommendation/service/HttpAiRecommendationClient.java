package com.govscheme.recommendation.service;

import com.govscheme.recommendation.dto.AiRecommendRequest;
import com.govscheme.recommendation.dto.AiRecommendResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.http.HttpClient;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

/** Calls POST /ai/recommend on the AI service, with short timeouts. */
@Component
public class HttpAiRecommendationClient implements AiRecommendationClient {

    private static final String RECOMMEND_PATH = "/ai/recommend";

    private final RestClient restClient;

    public HttpAiRecommendationClient(
            @Value("${ai.service.base-url}") String baseUrl,
            @Value("${ai.service.connect-timeout-ms}") long connectTimeoutMs,
            @Value("${ai.service.read-timeout-ms}") long readTimeoutMs) {

        HttpClient httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(Duration.ofMillis(connectTimeoutMs))
                .build();

        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(Duration.ofMillis(readTimeoutMs));

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(requestFactory)
                .build();
    }

    @Override
    public AiRecommendResponse recommend(AiRecommendRequest request) {
        try {
            AiRecommendResponse response = restClient.post()
                    .uri(RECOMMEND_PATH)
                    .body(request)
                    .retrieve()
                    .body(AiRecommendResponse.class);

            if (response == null) {
                throw new AiServiceException("AI service returned an empty response");
            }
            return response;

        } catch (RestClientResponseException ex) {
            throw new AiServiceException(
                    "AI service answered with HTTP " + ex.getStatusCode().value(), ex);

        } catch (ResourceAccessException ex) {
            if (hasCause(ex, HttpTimeoutException.class) || hasCause(ex, SocketTimeoutException.class)) {
                throw new AiServiceException("AI service timed out", ex);
            }
            if (hasCause(ex, ConnectException.class)) {
                throw new AiServiceException("AI service refused the connection", ex);
            }
            throw new AiServiceException("AI service could not be reached", ex);

        } catch (RestClientException ex) {
            throw new AiServiceException("AI service response could not be read", ex);
        }
    }

    private static boolean hasCause(Throwable error, Class<? extends Throwable> type) {
        for (Throwable current = error; current != null; current = current.getCause()) {
            if (type.isInstance(current)) {
                return true;
            }
        }
        return false;
    }
}