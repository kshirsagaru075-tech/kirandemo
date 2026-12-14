package com.kirandemo.core.service;

import com.kirandemo.core.config.ShivOsgiFactoryConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ShivOsgiFactoryServiceModelTest {

    @Mock
    private ShivOsgiFactoryConfig config;

    private ShivOsgiFactoryServiceModel serviceModel;

    @BeforeEach
    void setUp() {
        when(config.instanceName()).thenReturn("Shiv Default");
        when(config.serviceUrls()).thenReturn(new String[]{
                "www.facebook.com",
                "www.geeks.com"
        });

        serviceModel = new ShivOsgiFactoryServiceModel();
        serviceModel.activate(config);
    }

    @Test
    void getInstanceName() {
        assertEquals("Shiv Default", serviceModel.getInstanceName());
    }

    @Test
    void getServiceUrls() {
        assertArrayEquals(
                new String[]{"www.facebook.com", "www.geeks.com"},
                serviceModel.getServiceUrls()
        );
    }
}