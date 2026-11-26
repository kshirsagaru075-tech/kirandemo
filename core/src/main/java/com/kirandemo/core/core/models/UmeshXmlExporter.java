package com.kirandemo.core.core.models;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.apache.sling.models.export.spi.ModelExporter;
import org.apache.sling.models.factory.ExportException;
import org.osgi.service.component.annotations.Component;

import java.util.Map;

@Component(service = ModelExporter.class)
public class UmeshXmlExporter implements ModelExporter {

    private static final String EXPORTER_NAME = "umeshXml";

    @Override
    public boolean isSupported(Class<?> aClass) {
        return true;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T export(Object model, Class<T> aClass, Map<String, String> options) throws ExportException {
        if (String.class.equals(aClass)) {
            XmlMapper xmlMapper = new XmlMapper();
            try {
                return (T) xmlMapper.writeValueAsString(model);
            } catch (JsonProcessingException e) {
                throw new ExportException(e);
            }
        }
        return null;
    }

    @Override
    public String getName() {
        return EXPORTER_NAME;
    }
}