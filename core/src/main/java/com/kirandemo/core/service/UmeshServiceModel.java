package com.kirandemo.core.service;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.metatype.annotations.Designate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component(
        service = UmeshService.class,
        immediate = true
)
@Designate(ocd = UmeshOsgiConfig.class)
public class UmeshServiceModel implements UmeshService {

    private String firstName;
    private String lastName;
    private List<String> countries;

    @Activate
    @Modified
    protected void activate(UmeshOsgiConfig config) {
        this.firstName = config.firstName();
        this.lastName = config.lastName();
        this.countries = config.countries() != null
                ? Arrays.asList(config.countries())
                : Collections.emptyList();
    }

    @Override
    public String getMessage() {
        return "Service 1 active for " + firstName;
    }

    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public String getLastName() {
        return lastName;
    }

    @Override
    public List<String> getCountries() {
        return countries != null ? countries : Collections.emptyList();
    }
}