package com.github.enerccio.marginalia.extensions.mangagenerator;

import com.github.enerccio.llm.commons.domain.service.TemplateService;
import com.github.enerccio.llm.commons.domain.service.impl.TemplateServiceImpl;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptTemplates;
import org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor;
import org.springframework.beans.factory.aspectj.AnnotationBeanConfigurerAspect;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;

import java.lang.reflect.Proxy;

/** The engine of the prompts, without the application. */
public final class TestTemplates {

    private static final TemplateService SERVICE = service();
    public static final PromptTemplates TEMPLATES = new PromptTemplates(SERVICE, null);

    private TestTemplates() {
    }

    private static TemplateService service() {
        try {
            TemplateServiceImpl service = new TemplateServiceImpl();
            service.afterPropertiesSet();
            return service;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /** Gives the components their services; a text of the application is the name of its key. */
    public static void wire() {
        DefaultListableBeanFactory beans = new DefaultListableBeanFactory();
        beans.registerSingleton("templateService", SERVICE);
        beans.registerSingleton("localization", Proxy.newProxyInstance(TestTemplates.class.getClassLoader(), new Class<?>[]{Localization.class},
                (_, method, arguments) -> method.getReturnType() == String.class ? String.valueOf(arguments[0]) : null));
        AutowiredAnnotationBeanPostProcessor autowired = new AutowiredAnnotationBeanPostProcessor();
        autowired.setBeanFactory(beans);
        beans.addBeanPostProcessor(autowired);
        AnnotationBeanConfigurerAspect.aspectOf().setBeanFactory(beans);
    }
}
