package com.kirandemo.core.servlets;

import com.kirandemo.core.service.KiranQueryBuilderService;
import com.kirandemo.core.service.KiranQueryBuilderService.SearchResponse;
import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;
import org.apache.sling.api.resource.ResourceResolver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AemContextExtension.class)
class KiranSearchServletTest {

    private final AemContext context = new AemContext();

    @Test
    void shouldReturnJsonWhenServiceIsNotInjected() throws IOException {
        KiranSearchServlet servlet = new KiranSearchServlet();
        context.request().setQueryString("q=kiran&page=1&limit=10");

        servlet.doGet(context.request(), context.response());

        String contentType = context.response().getContentType();
        assertNotNull(contentType);
        assertTrue(contentType.startsWith("application/json"));
        assertEquals("UTF-8", context.response().getCharacterEncoding());
        String body = context.response().getOutputAsString();
        assertTrue(body.contains("\"totalMatches\":0"));
        assertTrue(body.contains("\"results\":[]"));
    }

    @Test
    void shouldReturnJsonWithResultsAndPagination() throws Exception {
        KiranSearchServlet servlet = new KiranSearchServlet();
        KiranQueryBuilderService stubService = new KiranQueryBuilderService() {
            @Override
            public SearchResponse searchPages(ResourceResolver resolver,
                                              String rootPath,
                                              String fulltext,
                                              int page,
                                              int limit) {
                if ("/content/kirandemo".equals(rootPath) && "kiran".equals(fulltext) && page == 2 && limit == 5) {
                    return new SearchResponse(
                            Arrays.asList("/content/kirandemo/en/a", "/content/kirandemo/en/b"),
                            12L,
                            5L,
                            5
                    );
                }
                return new SearchResponse(Collections.emptyList(), 0L, 0L, limit);
            }
        };

        injectService(servlet, stubService);
        context.request().setQueryString("q=kiran&page=2&limit=5");

        servlet.doGet(context.request(), context.response());

        String contentType = context.response().getContentType();
        assertNotNull(contentType);
        assertTrue(contentType.startsWith("application/json"));
        String body = context.response().getOutputAsString();
        assertTrue(body.contains("\"totalMatches\":12"));
        assertTrue(body.contains("\"startIndex\":5"));
        assertTrue(body.contains("\"limit\":5"));
        assertTrue(body.contains("\"/content/kirandemo/en/a\""));
        assertTrue(body.contains("\"/content/kirandemo/en/b\""));
    }

    private void injectService(KiranSearchServlet servlet, KiranQueryBuilderService service) throws Exception {
        Field field = KiranSearchServlet.class.getDeclaredField("queryBuilderService");
        field.setAccessible(true);
        field.set(servlet, service);
    }
}