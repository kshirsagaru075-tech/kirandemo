package com.kirandemo.core.service;

import com.kirandemo.core.config.KiranOsgiConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class KiranServiceModelTest {

    private KiranServiceModel kiranServiceModel;

    @Mock
    private KiranOsgiConfig config;

    @BeforeEach
    void setUp() {
        when(config.cityName()).thenReturn("Nagpur");
        when(config.pinCode()).thenReturn("440001");

        kiranServiceModel = new KiranServiceModel();
        kiranServiceModel.activate(config);
    }

    @Test
    void getCityName() {
        assertEquals("Nagpur", kiranServiceModel.getCityName());
    }

    @Test
    void getPinCode() {
        assertEquals("440001", kiranServiceModel.getPinCode());
    }
}