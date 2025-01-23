/**
 * packageName  : com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.autoProxy
 * fileName     : HttpInterfaceFactoryBeanFactoryPostProcessorRegistrar
 * author       : SangHoon
 * date         : 2025-01-17
 * description  : HttpInterface Proxy 객체 자동 생성(유효성 검사)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-17          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.autoProxy;

import com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.SimpleHttpInterfaceFactory;
import org.springframework.beans.factory.annotation.AnnotatedBeanDefinition;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.Set;

@Configuration(proxyBeanMethods = false)
public class HttpInterfaceFactoryBeanFactoryPostProcessorRegistrar {

    @Bean
    public HttpInterfaceFactoryBeanFactoryPostProcessor beanFactoryPostProcessor(ApplicationContext context, SimpleHttpInterfaceFactory factory) {
        Set<BeanDefinition> beanDefinitions = findHttpInterfaceBeanDefinitions(findBasePackage(context), context);
        return new HttpInterfaceFactoryBeanFactoryPostProcessor(factory, beanDefinitions);
    }

    public String findBasePackage(ApplicationContext applicationContext) {
        return applicationContext.getBeansWithAnnotation(SpringBootApplication.class)
                .values()
                .stream()
                .map(v -> v.getClass().getPackage().getName())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("SpringBootApplication annotation not found"));
    }

    public Set<BeanDefinition> findHttpInterfaceBeanDefinitions(String basePackage, ApplicationContext context) {
        ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false, context.getEnvironment()) {
            @Override
            protected boolean isCandidateComponent(AnnotatedBeanDefinition beanDefinition) {
                return beanDefinition.getMetadata().isInterface()
                        && beanDefinition.getMetadata().hasAnnotation(HttpExchange.class.getName());
            }
        };

        scanner.addIncludeFilter(new AnnotationTypeFilter(HttpExchange.class));
        return scanner.findCandidateComponents(basePackage);
    }

}
