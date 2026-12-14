package com.kirandemo.core.models;

import com.kirandemo.core.service.KiranService;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;

@Model(
        adaptables = {SlingHttpServletRequest.class, Resource.class},
        adapters = Kiran.class,
        resourceType = "kirandemo/components/umesh",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class KiranModel implements Kiran {

    @OSGiService
    private KiranService kiranService;

    @Override
    public String getCityName() {
        return kiranService != null ? kiranService.getCityName() : null;
    }

    @Override
    public String getPinCode() {
        return kiranService != null ? kiranService.getPinCode() : null;
    }
}