package com.kirandemo.core.core.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public interface Umesh {

    @JsonProperty(value = "first-name")
    String getFirstName();

    @JsonProperty(value = "last-name")
    String getLastName();

    boolean isProfessor();

    List<UmeshModel.BookDetail> getBookDetails();

    List<UmeshModel.UmeshBooks> getUmeshBooks();

    @JsonProperty(value = "service-message")
    String getServiceMessage();

    @JsonProperty(value = "service-message-two")
    String getServiceMessageTwo();

    @JsonProperty(value = "service-first-name")
    String getServiceFirstName();

    @JsonProperty(value = "service-last-name")
    String getServiceLastName();

    @JsonProperty(value = "service-countries")
    List<String> getServiceCountries();

    @JsonProperty(value = "service-two-first-name")
    String getServiceTwoFirstName();

    @JsonProperty(value = "service-two-last-name")
    String getServiceTwoLastName();

    @JsonProperty(value = "service-two-countries")
    List<String> getServiceTwoCountries();
}