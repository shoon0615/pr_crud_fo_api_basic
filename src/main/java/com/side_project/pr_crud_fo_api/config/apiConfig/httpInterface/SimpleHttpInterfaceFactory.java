/**
 * packageName  : com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface
 * fileName     : SimpleHttpInterfaceFactory
 * author       : SangHoon
 * date         : 2025-01-17
 * description  : HttpInterface Proxy 객체 생성 구현체
 *                  httpInterface 는 Spring 에서 자동으로 Proxy 객체 생성이 안되고, 컴포넌트 스캔 대상이 아니기에 config 설정 필요

 *                  [출처] https://mangkyu.tistory.com/291 참조
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-17          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Slf4j
@RequiredArgsConstructor
public class SimpleHttpInterfaceFactory implements HttpInterfaceFactory {

    private final RestClient restClient;
    private final ConfigurableBeanFactory configurableBeanFactory;

    @Override
    public <S> S create(Class<S> clientClass) {
        return this.create(clientClass, restClient);
    }

    public <S> S create(Class<S> clientClass, RestClient restClient) {
        HttpExchange httpExchange = AnnotationUtils.getAnnotation(clientClass, HttpExchange.class);
        if (httpExchange == null) {
            throw new IllegalStateException("HttpExchange annotation not found");
        }

        if (!StringUtils.hasText(httpExchange.url())) {
            throw new IllegalArgumentException("HttpExchange url is empty");
        }

        return HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(restClient.mutate().baseUrl(httpExchange.url()).build()))
                .embeddedValueResolver(configurableBeanFactory::resolveEmbeddedValue)
                .build()
                .createClient(clientClass);
    }

}
