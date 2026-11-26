package com.kirandemo.core.core.service;

import org.osgi.service.component.annotations.Component;

@Component(service = UmeshService.class, immediate = true)
public class UmeshServiceTwoModel implements UmeshService {

    @Override
    public String getMessage() {
        return "Hello from Umesh Service 2";
    }
}