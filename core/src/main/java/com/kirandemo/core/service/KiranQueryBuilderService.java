package com.kirandemo.core.service;

import com.day.cq.search.PredicateGroup;
import com.day.cq.search.Query;
import com.day.cq.search.QueryBuilder;
import com.day.cq.search.result.Hit;
import com.day.cq.search.result.SearchResult;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.Session;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component(service = KiranQueryBuilderService.class)
public class KiranQueryBuilderService {

    private static final Logger LOG = LoggerFactory.getLogger(KiranQueryBuilderService.class);

    @Reference
    private QueryBuilder queryBuilder;

    public SearchResponse searchPages(ResourceResolver resolver,
                                      String rootPath,
                                      String fulltext,
                                      int page,
                                      int limit) {
        int safeLimit = limit > 0 ? Math.min(limit, 100) : 10;
        int safePage = Math.max(page, 1);

        if (resolver == null || queryBuilder == null) {
            return new SearchResponse(Collections.emptyList(), 0, 0, safeLimit);
        }

        Session session = resolver.adaptTo(Session.class);
        if (session == null) {
            return new SearchResponse(Collections.emptyList(), 0, 0, safeLimit);
        }

        int offset = (safePage - 1) * safeLimit;

        Map<String, String> map = new HashMap<>();
        map.put("type", "cq:Page");
        map.put("path", (rootPath == null || rootPath.isBlank()) ? "/content/kirandemo" : rootPath);
        if (fulltext != null && !fulltext.isBlank()) {
            map.put("fulltext", fulltext.trim());
        }
        map.put("p.offset", String.valueOf(offset));
        map.put("p.limit", String.valueOf(safeLimit));
        map.put("p.guessTotal", "true");

        Query query = queryBuilder.createQuery(PredicateGroup.create(map), session);
        SearchResult result = query.getResult();

        List<String> paths = new ArrayList<>();
        for (Hit hit : result.getHits()) {
            try {
                Resource res = hit.getResource();
                if (res != null) {
                    paths.add(res.getPath());
                }
            } catch (Exception e) {
                LOG.warn("Error reading hit resource", e);
            }
        }

        return new SearchResponse(paths, result.getTotalMatches(), result.getStartIndex(), safeLimit);
    }

    public static class SearchResponse {
        private final List<String> paths;
        private final long totalMatches;
        private final long startIndex;
        private final int limit;

        public SearchResponse(List<String> paths, long totalMatches, long startIndex, int limit) {
            this.paths = paths;
            this.totalMatches = totalMatches;
            this.startIndex = startIndex;
            this.limit = limit;
        }

        public List<String> paths() {
            return paths;
        }

        public long totalMatches() {
            return totalMatches;
        }

        public long startIndex() {
            return startIndex;
        }

        public int limit() {
            return limit;
        }
    }
}