package com.kirandemo.core.models;

import com.kirandemo.core.service.KiranQueryBuilderService;
import com.kirandemo.core.service.KiranQueryBuilderService.SearchResponse;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.models.annotations.Default;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.InjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;
import org.apache.sling.models.annotations.injectorspecific.RequestAttribute;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;

import javax.annotation.PostConstruct;
import java.util.Collections;
import java.util.List;

@Model(adaptables = SlingHttpServletRequest.class)
public class KiranSearchModel {

    @OSGiService(injectionStrategy = InjectionStrategy.OPTIONAL)
    private KiranQueryBuilderService queryBuilderService;

    @SlingObject
    private ResourceResolver resourceResolver;

    @RequestAttribute(injectionStrategy = InjectionStrategy.OPTIONAL)
    @Default(values = "/content/kirandemo")
    private String rootPath;

    @RequestAttribute(injectionStrategy = InjectionStrategy.OPTIONAL)
    private String queryText;

    @RequestAttribute(injectionStrategy = InjectionStrategy.OPTIONAL)
    @Default(intValues = 1)
    private int page;

    @RequestAttribute(injectionStrategy = InjectionStrategy.OPTIONAL)
    @Default(intValues = 10)
    private int limit;

    private SearchResponse response;

    @PostConstruct
    protected void init() {
        if (queryBuilderService == null) {
            response = new SearchResponse(Collections.emptyList(), 0, 0, Math.max(limit, 1));
            return;
        }
        response = queryBuilderService.searchPages(resourceResolver, rootPath, queryText, page, limit);
    }

    public List<String> getResults() {
        return response.paths();
    }

    public long getTotalMatches() {
        return response.totalMatches();
    }

    public long getStartIndex() {
        return response.startIndex();
    }

    public int getLimit() {
        return response.limit();
    }
}