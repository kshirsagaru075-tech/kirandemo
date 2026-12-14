package com.kirandemo.core.config;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(
        name = "Shiv OSGi Factory Configuration",
        description = "Factory configuration for Shiv custom component"
)
public @interface ShivOsgiFactoryConfig {

    @AttributeDefinition(
            name = "Instance Name",
            description = "Name for this Shiv factory configuration instance"
    )
    String instanceName() default "Shiv Default";

    @AttributeDefinition(
            name = "Service URLs",
            description = "URLs configured for this Shiv instance"
    )
    String[] serviceUrls() default {};
}