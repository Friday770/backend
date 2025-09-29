package com.laboratory.business.config;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.support.BeanDefinitionReaderUtils;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.type.filter.TypeFilter;

@Configuration
public class ServiceConfig {

    @Bean
    public static BeanDefinitionRegistryPostProcessor beanDefinitionRegistryPostProcessor() {
        return new BeanDefinitionRegistryPostProcessor() {
            @Override
            public void postProcessBeanDefinitionRegistry(@NotNull BeanDefinitionRegistry registry) throws BeansException {
                ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false);
                TypeFilter include = (mr, mrf) -> {
                    var cm = mr.getClassMetadata();
                    String name = cm.getClassName();
                    return name.endsWith("ServiceImpl") && !cm.isAbstract() && !cm.isInterface();
                };
                scanner.addIncludeFilter(include);
                scanner.findCandidateComponents("com.laboratory.business.service.impl")
                        .forEach(
                                bd -> registry.registerBeanDefinition(
                                        BeanDefinitionReaderUtils.generateBeanName(bd, registry),
                                        bd
                                )
                        );
            }
        };
    }

}
