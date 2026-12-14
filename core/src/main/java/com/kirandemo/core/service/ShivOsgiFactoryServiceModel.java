package com.kirandemo.core.service;

import com.kirandemo.core.config.ShivOsgiFactoryConfig;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.ConfigurationPolicy;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.metatype.annotations.Designate;

@Component(
        service = ShivOsgiFactoryServiceModel.class,
        configurationPolicy = ConfigurationPolicy.REQUIRE,
        immediate = true
)
@Designate(ocd = ShivOsgiFactoryConfig.class, factory = true)
public class ShivOsgiFactoryServiceModel {

    private String instanceName;
    private String[] serviceUrls;

    @Activate
    @Modified
    protected void activate(ShivOsgiFactoryConfig config) {
        if (config != null) {
            this.instanceName = config.instanceName();
            this.serviceUrls = config.serviceUrls();
        }
    }

    public String getInstanceName() {
        return instanceName;
    }

    public String[] getServiceUrls() {
        return serviceUrls;
    }
}