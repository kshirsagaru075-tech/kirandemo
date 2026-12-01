package com.kirandemo.core.core.service;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(
        name = "Umesh OSGi Configuration 2",
        description = "OSGi configuration for UmeshServiceTwoModel"
)
public @interface UmeshOsgiConfigTwo {

    @AttributeDefinition(
            name = "First Name",
            description = "Enter First Name",
            type = AttributeType.STRING
    )
    String firstName() default "Umesh";

    @AttributeDefinition(
            name = "Last Name",
            description = "Enter Last Name",
            type = AttributeType.STRING
    )
    String lastName() default "Kshirsagar";

    @AttributeDefinition(
            name = "Countries",
            description = "List of Countries",
            type = AttributeType.STRING
    )
    String[] countries() default {"IN", "US"};
}