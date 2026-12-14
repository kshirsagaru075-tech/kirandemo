package com.kirandemo.core.models;

import com.kirandemo.core.service.ShivOsgiFactoryServiceModel;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;

import java.util.Collections;
import java.util.List;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class ShivOsgiFactoryModel {

    @OSGiService
    private List<ShivOsgiFactoryServiceModel> factoryServices;

    public List<ShivOsgiFactoryServiceModel> getFactoryServices() {
        return factoryServices != null ? factoryServices : Collections.emptyList();
    }
}