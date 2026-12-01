package com.kirandemo.core.core.service;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.metatype.annotations.Designate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component(
        service = UmeshService.class,
        name = "com.kirandemo.core.core.service.UmeshServiceTwoModel",
        immediate = true
)
@Designate(ocd = UmeshOsgiConfigTwo.class)
public class UmeshServiceTwoModel implements UmeshService {

    private String firstName = "Umesh";
    private String lastName = "Kshirsagar";
    private List<String> countries = Collections.unmodifiableList(Arrays.asList("IN", "US"));

    @Activate
    @Modified
    protected void activate(UmeshOsgiConfigTwo config) {
        if (config != null) {
            this.firstName = config.firstName();
            this.lastName = config.lastName();
            this.countries = config.countries() != null
                    ? Collections.unmodifiableList(Arrays.asList(config.countries()))
                    : Collections.emptyList();
        }
    }

    @Override
    public String getMessage() {
        return "Service 2: " + firstName + " " + lastName;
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
        return countries;
    }
}