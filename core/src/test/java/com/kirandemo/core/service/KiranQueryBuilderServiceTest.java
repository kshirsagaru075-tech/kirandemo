package com.kirandemo.core.service;

import com.day.cq.search.PredicateGroup;
import com.day.cq.search.Query;
import com.day.cq.search.QueryBuilder;
import com.day.cq.search.result.Hit;
import com.day.cq.search.result.SearchResult;
import com.kirandemo.core.service.KiranQueryBuilderService.SearchResponse;
import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;

import javax.jcr.Session;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(AemContextExtension.class)
class KiranQueryBuilderServiceTest {

    private final AemContext context = new AemContext();

    @Test
    void shouldReturnSafeEmptyResponseWhenResolverIsNull() {
        KiranQueryBuilderService service = new KiranQueryBuilderService();

        SearchResponse response = service.searchPages(null, "/content/kirandemo", "kiran", 1, 10);

        assertNotNull(response);
        assertTrue(response.paths().isEmpty());
        assertEquals(0L, response.totalMatches());
        assertEquals(0L, response.startIndex());
        assertEquals(10, response.limit());
    }

    @Test
    void shouldReturnSafeEmptyResponseWhenQueryBuilderIsMissing() {
        KiranQueryBuilderService service = new KiranQueryBuilderService();

        SearchResponse response = service.searchPages(
                context.resourceResolver(), "/content/kirandemo", "kiran", 1, 10
        );

        assertNotNull(response);
        assertTrue(response.paths().isEmpty());
        assertEquals(0L, response.totalMatches());
        assertEquals(0L, response.startIndex());
        assertEquals(10, response.limit());
    }

    @Test
    void shouldReturnPaginatedSearchResults() throws Exception {
        KiranQueryBuilderService service = new KiranQueryBuilderService();

        ResourceResolver resolver = mock(ResourceResolver.class);
        Session session = mock(Session.class);
        QueryBuilder queryBuilder = mock(QueryBuilder.class);
        Query query = mock(Query.class);
        SearchResult result = mock(SearchResult.class);
        Hit hit1 = mock(Hit.class);
        Hit hit2 = mock(Hit.class);
        Resource res1 = mock(Resource.class);
        Resource res2 = mock(Resource.class);

        when(resolver.adaptTo(Session.class)).thenReturn(session);
        when(queryBuilder.createQuery(any(PredicateGroup.class), eq(session))).thenReturn(query);
        when(query.getResult()).thenReturn(result);

        when(res1.getPath()).thenReturn("/content/kirandemo/en/page1");
        when(res2.getPath()).thenReturn("/content/kirandemo/en/page2");
        when(hit1.getResource()).thenReturn(res1);
        when(hit2.getResource()).thenReturn(res2);
        when(result.getHits()).thenReturn(Arrays.asList(hit1, hit2));
        when(result.getTotalMatches()).thenReturn(15L);
        when(result.getStartIndex()).thenReturn(5L);

        injectQueryBuilder(service, queryBuilder);

        SearchResponse response = service.searchPages(resolver, "/content/kirandemo", "kiran", 2, 5);

        assertNotNull(response);
        assertEquals(2, response.paths().size());
        assertEquals("/content/kirandemo/en/page1", response.paths().get(0));
        assertEquals("/content/kirandemo/en/page2", response.paths().get(1));
        assertEquals(15L, response.totalMatches());
        assertEquals(5L, response.startIndex());
        assertEquals(5, response.limit());
    }

    @Test
    void shouldHandleEmptyHitsGracefully() throws Exception {
        KiranQueryBuilderService service = new KiranQueryBuilderService();

        ResourceResolver resolver = mock(ResourceResolver.class);
        Session session = mock(Session.class);
        QueryBuilder queryBuilder = mock(QueryBuilder.class);
        Query query = mock(Query.class);
        SearchResult result = mock(SearchResult.class);

        when(resolver.adaptTo(Session.class)).thenReturn(session);
        when(queryBuilder.createQuery(any(PredicateGroup.class), eq(session))).thenReturn(query);
        when(query.getResult()).thenReturn(result);
        when(result.getHits()).thenReturn(Collections.emptyList());
        when(result.getTotalMatches()).thenReturn(0L);
        when(result.getStartIndex()).thenReturn(0L);

        injectQueryBuilder(service, queryBuilder);

        SearchResponse response = service.searchPages(resolver, null, "   ", 0, -5);

        assertNotNull(response);
        assertTrue(response.paths().isEmpty());
        assertEquals(0L, response.totalMatches());
        assertEquals(10, response.limit());
        Mockito.verify(queryBuilder).createQuery(any(PredicateGroup.class), eq(session));
    }

    private void injectQueryBuilder(KiranQueryBuilderService service, QueryBuilder queryBuilder) throws Exception {
        Field field = KiranQueryBuilderService.class.getDeclaredField("queryBuilder");
        field.setAccessible(true);
        field.set(service, queryBuilder);
    }
}