package com.kirandemo.core.core.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.kirandemo.core.core.service.UmeshService;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Default;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Exporter;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.Collections;
import java.util.List;

@Model(
        adaptables = {SlingHttpServletRequest.class, Resource.class},
        adapters = Umesh.class,
        resourceType = "kirandemo/components/umesh",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
@Exporter(name = "jackson", extensions = "json")
@JsonRootName("umesh-exporter")
public class UmeshModel implements Umesh {

    @OSGiService(filter = "(component.name=com.kirandemo.core.core.service.UmeshServiceModel)")
    private UmeshService umeshService;

    @OSGiService(filter = "(component.name=com.kirandemo.core.core.service.UmeshServiceTwoModel)")
    private UmeshService umeshServiceTwo;

    @ValueMapValue
    @Default(values = "Umesh")
    private String fname;

    @ValueMapValue
    private String lname;

    @ValueMapValue
    private boolean professor;

    @ChildResource(name = "bookdetailswithmap")
    private List<BookDetail> bookDetails;

    @ChildResource(name = "umeshbooks")
    private List<UmeshBooks> umeshBooks;

    @Override
    @JsonProperty(value = "first-name")
    public String getFirstName() {
        return fname;
    }

    @Override
    @JsonProperty(value = "last-name")
    public String getLastName() {
        return lname;
    }

    @Override
    public boolean isProfessor() {
        return professor;
    }

    @Override
    public List<BookDetail> getBookDetails() {
        return bookDetails != null ? Collections.unmodifiableList(bookDetails) : Collections.emptyList();
    }

    @Override
    public List<UmeshBooks> getUmeshBooks() {
        return umeshBooks != null ? Collections.unmodifiableList(umeshBooks) : Collections.emptyList();
    }

    @Override
    @JsonProperty(value = "service-message")
    public String getServiceMessage() {
        return umeshService != null ? umeshService.getMessage() : "Service not available";
    }

    @Override
    @JsonProperty(value = "service-message-two")
    public String getServiceMessageTwo() {
        return umeshServiceTwo != null ? umeshServiceTwo.getMessage() : "Service 2 not available";
    }

    @Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
    public static class BookDetail {

        @ValueMapValue
        private String bookname;

        @ValueMapValue
        private String booksubject;

        public String getBookname() {
            return bookname;
        }

        public String getBooksubject() {
            return booksubject;
        }
    }

    @Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
    public static class UmeshBooks {

        @ValueMapValue
        private String categoryname;

        @ChildResource(name = "books")
        private List<BookDetail> books;

        public String getCategoryname() {
            return categoryname;
        }

        public List<BookDetail> getBooks() {
            return books != null ? Collections.unmodifiableList(books) : Collections.emptyList();
        }
    }
}