package com.kirandemo.core.servlets;

import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.testing.mock.sling.servlet.MockSlingHttpServletRequest;
import org.apache.sling.testing.mock.sling.servlet.MockSlingHttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AemContextExtension.class)
class UmeshInfoServletTest {

    private final AemContext context = new AemContext();
    private UmeshInfoServlet servlet;

    @BeforeEach
    void setUp() {
        servlet = new UmeshInfoServlet();
        Resource resource = context.create().resource("/content/kirandemo/us/en/jcr:content",
                "sling:resourceType", "kirandemo/components/page",
                "jcr:title", "English Home");
        context.currentResource(resource);
    }

    @Test
    void testDoGetWithQueryParam() throws IOException {
        MockSlingHttpServletRequest request = context.request();
        MockSlingHttpServletResponse response = context.response();

        Map<String, Object> params = new HashMap<>();
        params.put("user", "Kiran");
        request.setParameterMap(params);

        servlet.doGet(request, response);

        assertEquals(200, response.getStatus());
        assertEquals("application/json;charset=UTF-8", response.getContentType());
        String output = response.getOutputAsString();
        assertTrue(output.contains("\"method\":\"GET\""));
        assertTrue(output.contains("\"owner\":\"Kiran\""));
        assertTrue(output.contains("\"pageTitle\":\"English Home\""));
    }

    @Test
    void testDoPostFormSubmission() throws IOException {
        MockSlingHttpServletRequest request = context.request();
        MockSlingHttpServletResponse response = context.response();

        Map<String, Object> formParams = new HashMap<>();
        formParams.put("name", "Umesh");
        formParams.put("city", "Nagpur");
        request.setParameterMap(formParams);

        servlet.doPost(request, response);

        assertEquals(200, response.getStatus());
        String output = response.getOutputAsString();
        assertTrue(output.contains("\"status\":\"submitted\""));
        assertTrue(output.contains("\"method\":\"POST\""));
        assertTrue(output.contains("\"name\":\"Umesh\""));
        assertTrue(output.contains("\"city\":\"Nagpur\""));
    }
}