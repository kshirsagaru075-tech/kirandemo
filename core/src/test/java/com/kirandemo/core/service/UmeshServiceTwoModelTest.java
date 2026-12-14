package com.kirandemo.core.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UmeshServiceTwoModelTest {

    private UmeshServiceTwoModel umeshServiceTwoModel;

    @Mock
    private UmeshOsgiConfigTwo config;

    @BeforeEach
    void setUp() {
        String[] expectedCountries = {"IN", "US"};

        when(config.countries()).thenReturn(expectedCountries);

        umeshServiceTwoModel = new UmeshServiceTwoModel();
        umeshServiceTwoModel.activate(config);
    }

    @Test
    void getCountries() {
        List<String> expected = Arrays.asList("IN", "US");
        assertEquals(expected, umeshServiceTwoModel.getCountries());
    }
}