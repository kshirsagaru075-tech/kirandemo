package com.kirandemo.core.models;

import com.kirandemo.core.service.KiranQueryBuilderService;
import com.kirandemo.core.service.KiranQueryBuilderService.SearchResponse;
import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;
import org.apache.sling.api.resource.ResourceResolver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AemContextExtension.class)
class KiranSearchModelTest {

    private final AemContext context = new AemContext();

    @Test
    void shouldAdaptRequestWhenServiceIsMissing() {
        context.request().setAttribute("rootPath", "/content/kirandemo");
        context.request().setAttribute("queryText", "kiran");
        context.request().setAttribute("page", 1);
        context.request().setAttribute("limit", 10);

        KiranSearchModel model = context.request().adaptTo(KiranSearchModel.class);

        assertNotNull(model);
        assertTrue(model.getResults().isEmpty());
        assertEquals(0L, model.getTotalMatches());
        assertEquals(0L, model.getStartIndex());
        assertEquals(10, model.getLimit());
    }

    @Test
    void shouldReturnResultsFromRegisteredService() {
        KiranQueryBuilderService stubService = new KiranQueryBuilderService() {
            @Override
            public SearchResponse searchPages(ResourceResolver resolver,
                                              String rootPath,
                                              String fulltext,
                                              int page,
                                              int limit) {
                return new SearchResponse(
                        Arrays.asList("/content/kirandemo/en/home", "/content/kirandemo/en/about"),
                        25L,
                        10L,
                        5
                );
            }
        };

        context.registerService(KiranQueryBuilderService.class, stubService);
        context.request().setAttribute("rootPath", "/content/kirandemo");
        context.request().setAttribute("queryText", "kiran");
        context.request().setAttribute("page", 3);
        context.request().setAttribute("limit", 5);

        KiranSearchModel model = context.request().adaptTo(KiranSearchModel.class);

        assertNotNull(model);
        assertEquals(2, model.getResults().size());
        assertEquals("/content/kirandemo/en/home", model.getResults().get(0));
        assertEquals(25L, model.getTotalMatches());
        assertEquals(10L, model.getStartIndex());
        assertEquals(5, model.getLimit());
    }

    @Test
    void shouldFallbackToEmptyResultsOnUnknownQuery() {
        KiranQueryBuilderService stubService = new KiranQueryBuilderService() {
            @Override
            public SearchResponse searchPages(ResourceResolver resolver,
                                              String rootPath,
                                              String fulltext,
                                              int page,
                                              int limit) {
                return new SearchResponse(Collections.emptyList(), 0L, 0L, limit);
            }
        };

        context.registerService(KiranQueryBuilderService.class, stubService);
        KiranSearchModel model = context.request().adaptTo(KiranSearchModel.class);

        assertNotNull(model);
        assertTrue(model.getResults().isEmpty());
        assertEquals(0L, model.getTotalMatches());
    }
}