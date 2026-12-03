package com.kirandemo.core.service;

import com.kirandemo.core.config.KiranOsgiConfig;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.metatype.annotations.Designate;

@Component(
        service = KiranService.class,
        immediate = true
)
@Designate(ocd = KiranOsgiConfig.class)
public class KiranServiceModel implements KiranService {

    private String cityName;
    private String pinCode;

    @Activate
    @Modified
    protected void activate(KiranOsgiConfig config) {
        this.cityName = config.cityName();
        this.pinCode = config.pinCode();
    }

    @Override
    public String getCityName() {
        return cityName;
    }

    @Override
    public String getPinCode() {
        return pinCode;
    }
}