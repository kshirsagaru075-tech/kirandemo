package com.kirandemo.core.servlets;

import org.apache.commons.lang3.StringUtils;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletResourceTypes;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.propertytypes.ServiceDescription;

import javax.servlet.Servlet;
import java.io.IOException;

@Component(service = Servlet.class)
@SlingServletResourceTypes(
        resourceTypes = "kirandemo/components/page",
        selectors = "umeshinfo",
        extensions = "json",
        methods = {HttpConstants.METHOD_GET, HttpConstants.METHOD_POST}
)
@ServiceDescription("Umesh ResourceType Sling Servlet using DS 1.4")
public class UmeshInfoServlet extends SlingAllMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String user = StringUtils.defaultIfBlank(request.getParameter("user"), "Umesh");
        Resource resource = request.getResource();
        ValueMap properties = resource.getValueMap();
        String pageTitle = properties.get("jcr:title", resource.getName());

        String json = String.format(
                "{\"status\":\"ok\",\"method\":\"GET\",\"owner\":\"%s\",\"pageTitle\":\"%s\",\"resourcePath\":\"%s\"}",
                escapeJson(user),
                escapeJson(pageTitle),
                escapeJson(resource.getPath())
        );
        response.getWriter().write(json);
    }

    @Override
    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String name = StringUtils.defaultIfBlank(request.getParameter("name"), "Guest");
        String city = StringUtils.defaultIfBlank(request.getParameter("city"), "Nagpur");

        String json = String.format(
                "{\"status\":\"submitted\",\"method\":\"POST\",\"name\":\"%s\",\"city\":\"%s\"}",
                escapeJson(name),
                escapeJson(city)
        );
        response.getWriter().write(json);
    }

    private String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}