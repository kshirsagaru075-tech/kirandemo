package com.kirandemo.core.servlets;

import org.apache.commons.lang3.StringUtils;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.propertytypes.ServiceDescription;

import javax.servlet.Servlet;
import java.io.IOException;

@Component(service = Servlet.class)
@SlingServletPaths(value = "/bin/kirandemo/umeshpath")
@ServiceDescription("Umesh Path-Bound Sling Servlet using DS 1.4")
public class UmeshPathServlet extends SlingAllMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String topic = StringUtils.defaultIfBlank(request.getParameter("topic"), "path-servlet");
        String json = String.format(
                "{\"status\":\"ok\",\"method\":\"GET\",\"path\":\"/bin/kirandemo/umeshpath\",\"topic\":\"%s\"}",
                escapeJson(topic)
        );
        response.getWriter().write(json);
    }

    @Override
    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String user = StringUtils.defaultIfBlank(request.getParameter("user"), "Umesh");
        String city = StringUtils.defaultIfBlank(request.getParameter("city"), "Nagpur");

        String json = String.format(
                "{\"status\":\"submitted\",\"method\":\"POST\",\"user\":\"%s\",\"city\":\"%s\"}",
                escapeJson(user),
                escapeJson(city)
        );
        response.getWriter().write(json);
    }

    private String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}