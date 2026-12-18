package com.kirandemo.core.servlets;

import com.kirandemo.core.service.KiranQueryBuilderService;
import com.kirandemo.core.service.KiranQueryBuilderService.SearchResponse;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.Servlet;
import java.io.IOException;
import java.util.Collections;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.methods=" + HttpConstants.METHOD_GET,
                "sling.servlet.paths=/bin/kirandemo/search"
        }
)
public class KiranSearchServlet extends SlingSafeMethodsServlet {

    @Reference
    private KiranQueryBuilderService queryBuilderService;

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {
        String rootPath = request.getParameter("rootPath");
        if (rootPath == null || rootPath.isBlank()) {
            rootPath = "/content/kirandemo";
        }
        String queryText = request.getParameter("q");
        int page = parsePositiveInt(request.getParameter("page"), 1);
        int limit = parsePositiveInt(request.getParameter("limit"), 10);

        SearchResponse data = queryBuilderService != null
                ? queryBuilderService.searchPages(request.getResourceResolver(), rootPath, queryText, page, limit)
                : new SearchResponse(Collections.emptyList(), 0, 0, limit);

        StringBuilder json = new StringBuilder("{");
        json.append("\"totalMatches\":").append(data.totalMatches()).append(",");
        json.append("\"startIndex\":").append(data.startIndex()).append(",");
        json.append("\"limit\":").append(data.limit()).append(",");
        json.append("\"results\":[");
        for (int i = 0; i < data.paths().size(); i++) {
            if (i > 0) {
                json.append(",");
            }
            json.append("\"").append(escapeJson(data.paths().get(i))).append("\"");
        }
        json.append("]}");

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json.toString());
    }

    private int parsePositiveInt(String raw, int fallback) {
        if (raw == null || raw.isBlank()) {
            return fallback;
        }
        try {
            int val = Integer.parseInt(raw);
            return val > 0 ? val : fallback;
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private String escapeJson(String value) {
        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }
}