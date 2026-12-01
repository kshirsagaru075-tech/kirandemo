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
import org.apache.sling.models.annotations.injectorspecific.SlingObject;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.osgi.framework.BundleContext;
import org.osgi.framework.FrameworkUtil;
import org.osgi.framework.InvalidSyntaxException;
import org.osgi.framework.ServiceReference;

import javax.annotation.PostConstruct;
import java.util.Collection;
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

    private UmeshService umeshService;
    private UmeshService umeshServiceTwo;

    @SlingObject
    private Resource resource;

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

    @PostConstruct
    protected void init() {
        BundleContext bundleContext = FrameworkUtil.getBundle(UmeshModel.class) != null
                ? FrameworkUtil.getBundle(UmeshModel.class).getBundleContext()
                : null;
        if (bundleContext != null) {
            this.umeshService = getServiceByComponentName(
                    bundleContext, "com.kirandemo.core.core.service.UmeshServiceModel");
            this.umeshServiceTwo = getServiceByComponentName(
                    bundleContext, "com.kirandemo.core.core.service.UmeshServiceTwoModel");
        }
    }

    private UmeshService getServiceByComponentName(BundleContext bundleContext, String componentName) {
        try {
            Collection<ServiceReference<UmeshService>> refs = bundleContext.getServiceReferences(
                    UmeshService.class, "(component.name=" + componentName + ")");
            if (refs != null && !refs.isEmpty()) {
                return bundleContext.getService(refs.iterator().next());
            }
        } catch (InvalidSyntaxException ignored) {
            // Ignore invalid filter syntax
        }
        return null;
    }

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

    @Override
    @JsonProperty(value = "service-first-name")
    public String getServiceFirstName() {
        return umeshService != null ? umeshService.getFirstName() : null;
    }

    @Override
    @JsonProperty(value = "service-last-name")
    public String getServiceLastName() {
        return umeshService != null ? umeshService.getLastName() : null;
    }

    @Override
    @JsonProperty(value = "service-countries")
    public List<String> getServiceCountries() {
        return umeshService != null && umeshService.getCountries() != null
                ? Collections.unmodifiableList(umeshService.getCountries())
                : Collections.emptyList();
    }

    @Override
    @JsonProperty(value = "service-two-first-name")
    public String getServiceTwoFirstName() {
        return umeshServiceTwo != null ? umeshServiceTwo.getFirstName() : null;
    }

    @Override
    @JsonProperty(value = "service-two-last-name")
    public String getServiceTwoLastName() {
        return umeshServiceTwo != null ? umeshServiceTwo.getLastName() : null;
    }

    @Override
    @JsonProperty(value = "service-two-countries")
    public List<String> getServiceTwoCountries() {
        return umeshServiceTwo != null && umeshServiceTwo.getCountries() != null
                ? Collections.unmodifiableList(umeshServiceTwo.getCountries())
                : Collections.emptyList();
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