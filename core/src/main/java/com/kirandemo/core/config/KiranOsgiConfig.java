package com.kirandemo.core.config;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(
        name = "Kiran OSGi Configuration",
        description = "OSGi configuration for City Name and Pin Code"
)
public @interface KiranOsgiConfig {

    @AttributeDefinition(
            name = "City Name",
            description = "Enter City Name",
            type = AttributeType.STRING
    )
    String cityName() default "Nagpur";

    @AttributeDefinition(
            name = "Pin Code",
            description = "Enter Pin Code",
            type = AttributeType.STRING
    )
    String pinCode() default "440001";
}