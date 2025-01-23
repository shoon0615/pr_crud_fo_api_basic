/**
 * packageName  : com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.autoProxy
 * fileName     : HttpInterfaceAutoProxyAutoConfigure
 * author       : SangHoon
 * date         : 2025-01-17
 * description  : HttpInterface Proxy 객체 자동 생성
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-17          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.autoProxy;

import com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.SimpleHttpInterfaceFactory;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.web.client.RestClient;

@ConditionalOnProperty(
        prefix = "spring.web.httpinterface",
        name = {"enabled"},
        havingValue = "true",
        matchIfMissing = true
)
@Import({HttpInterfaceFactoryBeanFactoryPostProcessorRegistrar.class})
@Configuration(proxyBeanMethods = false)
public class HttpInterfaceAutoProxyAutoConfigure {

    /**
     * <pre>
     * componentScan 방지 및 Proxy 자동 생성
     * 같은 Bean 이면 에러가 나거나 덮어써지는데
     * componentScan -> EnableAutoConfiguration 순서로 진행되어 문제가 될 수 있음
     * 따라서 @ConditionalOnMissingBean 어노테이션을 통해 Bean 이 없을 경우에만 등록되도록 지정(이미 있으면 기존꺼 사용)
     * </pre>
     * @method       : httpInterfaceFactory
     * @author       : SangHoon
     * @date         : 2025-01-17 PM 4:19
     */
    @Bean
    @ConditionalOnMissingBean(SimpleHttpInterfaceFactory.class)
    public SimpleHttpInterfaceFactory httpInterfaceFactory(RestClient restClient, ConfigurableBeanFactory configurableBeanFactory) {
        return new SimpleHttpInterfaceFactory(restClient, configurableBeanFactory);
    }

}
