package org.springframework.samples.petclinic;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "test.application-context-capture", havingValue = "true")
class ApplicationContextCapture implements ApplicationContextAware {

    private static volatile ConfigurableApplicationContext capturedContext;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        capturedContext = (ConfigurableApplicationContext) applicationContext;
    }

    static ConfigurableApplicationContext getCapturedContext() {
        return capturedContext;
    }

    static void clear() {
        capturedContext = null;
    }
}
