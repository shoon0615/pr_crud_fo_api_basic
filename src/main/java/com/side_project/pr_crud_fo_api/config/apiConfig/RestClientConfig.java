/**
 * packageName  : com.side_project.pr_crud_fo_api.config.apiConfig
 * fileName     : RestClientConfig
 * author       : SangHoon
 * date         : 2025-01-09
 * description  : RestClient Bean 등록
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-09          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.config.apiConfig;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.config.ConnectionConfig;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.core5.util.Timeout;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.DefaultUriBuilderFactory;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class RestClientConfig {

    private final int CON_TIMEOUT = 2 * 1000;   // 연결 대기시간(Connect-Timeout)
    private final int RW_TIMEOUT = 3 * 1000;    // 읽기/쓰기 대기시간(Request Timeout)
    private final int RES_TIMEOUT = 5 * 1000;   // 응답 대기시간(Read Timeout)

    private final int MAX_TO_TOTAL = 200;       // 최대 커넥션 수(전체)
    private final int MAX_PER_ROUTE = 100;      // 최대 커넥션 수(서버별)

//    private RestClientProperties restClientProperties;

    /**
     * 기본 httpClient 설정
     * @method       : httpClient
     * @author       : SangHoon
     * @date         : 2025-01-09 PM 6:10
     */
    @Bean
    public CloseableHttpClient httpClient() {
        ConnectionConfig connectionConfig = ConnectionConfig.custom()
                .setConnectTimeout(Timeout.ofMilliseconds(CON_TIMEOUT))
                .setSocketTimeout(Timeout.ofMilliseconds(RES_TIMEOUT))
                .build();

        PoolingHttpClientConnectionManager connectionManager = PoolingHttpClientConnectionManagerBuilder.create()
                .setMaxConnTotal(MAX_TO_TOTAL)
                .setMaxConnPerRoute(MAX_PER_ROUTE)
                .setDefaultConnectionConfig(connectionConfig)
                .build();

        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectionRequestTimeout(Timeout.ofMilliseconds(RW_TIMEOUT))
                .setResponseTimeout(Timeout.ofMilliseconds(RES_TIMEOUT))
                .build();

        CloseableHttpClient httpClient = HttpClients.custom()
                .setConnectionManager(connectionManager)
                .setDefaultRequestConfig(requestConfig)
                .build();

        return httpClient;
    }

    /**
     * 기본 restClient 설정
     * @method       : restClient
     * @author       : SangHoon
     * @date         : 2025-01-09 PM 6:10
     */
    @Bean
    public RestClient restClient(RestClient.Builder builder, CloseableHttpClient httpClient) {
        DefaultUriBuilderFactory builderFactory = new DefaultUriBuilderFactory();
//        DefaultUriBuilderFactory builderFactory = new DefaultUriBuilderFactory("baseUrl");
        builderFactory.setEncodingMode(DefaultUriBuilderFactory.EncodingMode.VALUES_ONLY);

        return builder
                .requestFactory(new HttpComponentsClientHttpRequestFactory(httpClient))
                .uriBuilderFactory(builderFactory)
                .defaultHeaders(httpHeaders -> {
                    httpHeaders.add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
                    httpHeaders.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
                })
                .defaultStatusHandler(
                        HttpStatusCode::isError, (httpRequest, clientHttpResponse) -> {
                            log.error("[RestClient] Error: {}", clientHttpResponse);
                        }
                )
                .messageConverters(converters -> {
                    converters.removeIf(MappingJackson2HttpMessageConverter.class::isInstance);
                    converters.add(new MappingJackson2HttpMessageConverter(new ObjectMapper()));
                })
                /*.requestInitializer(request -> {
                    request.getHeaders().add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
                    request.getHeaders().add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
                })*/
                .requestInterceptor((httpRequest, body, clientHttpRequestExecution) -> {
                    log.info("[RestClient] Request: {} {}", httpRequest.getMethod(), httpRequest.getURI());
                    return clientHttpRequestExecution.execute(httpRequest, body);
                })
                .build();
    }

}
