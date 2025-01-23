/**
 * packageName  : com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.autoProxy
 * fileName     : HttpInterfaceFactoryBeanFactoryPostProcessor
 * author       : SangHoon
 * date         : 2025-01-17
 * description  : HttpInterface Proxy 객체 자동 생성(탐색 및 생성)
 * ===========================================================
 * DATE                 AUTHOR                NOTE
 * -----------------------------------------------------------
 * 2025-01-17          SangHoon             최초 생성
 */
package com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.autoProxy;

import com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.SimpleHttpInterfaceFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.util.ClassUtils;
import org.springframework.util.StringUtils;

import java.util.Set;

//@Component
@RequiredArgsConstructor
public class HttpInterfaceFactoryBeanFactoryPostProcessor implements BeanFactoryPostProcessor {

    private final SimpleHttpInterfaceFactory factory;
    private final Set<BeanDefinition> beanDefinitions;

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        this.beanDefinitions.stream()
                .filter(v -> StringUtils.hasText(v.getBeanClassName()))
                .forEach(v -> this.findClassAndRegisterAsSingletonBean(beanFactory, v));
    }

    private void findClassAndRegisterAsSingletonBean(
            ConfigurableListableBeanFactory beanFactory,
            BeanDefinition beanDefinition
    ) {
        beanFactory.registerSingleton(
                beanDefinition.getBeanClassName(),
                this.factory.create(this.findHttpInterfaceClass(beanDefinition))
        );
    }

    private Class<?> findHttpInterfaceClass(BeanDefinition beanDefinition) {
        try {
            return ClassUtils.forName(beanDefinition.getBeanClassName(), this.getClass().getClassLoader());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

}
