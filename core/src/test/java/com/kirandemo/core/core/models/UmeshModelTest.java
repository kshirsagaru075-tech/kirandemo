package com.kirandemo.core.core.models;

import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(AemContextExtension.class)
class UmeshModelTest {

    private final AemContext context = new AemContext();
    private UmeshModel umesh;

    @BeforeAll
    static void setUpBeforeAll() {
        System.setProperty("javax.xml.parsers.SAXParserFactory",
                "com.sun.org.apache.xerces.internal.jaxp.SAXParserFactoryImpl");
        System.setProperty("javax.xml.parsers.DocumentBuilderFactory",
                "com.sun.org.apache.xerces.internal.jaxp.DocumentBuilderFactoryImpl");
    }

    @BeforeEach
    void setUp() {
        context.addModelsForClasses(
                UmeshModel.class,
                UmeshModel.BookDetail.class,
                UmeshModel.UmeshBooks.class
        );
        context.load().json(
                "/com/kirandemo/core/core/models/UmeshModelTest.json",
                "/component"
        );
        context.currentResource("/component/umesh");
        umesh = context.request().adaptTo(UmeshModel.class);
    }

    @Test
    void getFirstName() {
        assertNotNull(umesh);
        assertEquals("UMESH", umesh.getFirstName());
    }

    @Test
    void getLastName() {
        assertNotNull(umesh);
        assertEquals("KSHIRSAGAR", umesh.getLastName());
    }

    @Test
    void isProfessor() {
        assertNotNull(umesh);
        assertTrue(umesh.isProfessor());
    }

    @Test
    void getBookDetails() {
        assertNotNull(umesh);
        List<UmeshModel.BookDetail> bookDetails = umesh.getBookDetails();
        assertNotNull(bookDetails);
        assertEquals(3, bookDetails.size());
        assertEquals("Book1", bookDetails.get(0).getBookname());
        assertEquals("goal", bookDetails.get(0).getBooksubject());
    }

    @Test
    void getUmeshBooks() {
        assertNotNull(umesh);
        List<UmeshModel.UmeshBooks> umeshBooks = umesh.getUmeshBooks();
        assertNotNull(umeshBooks);
        assertEquals(2, umeshBooks.size());
        assertEquals("Dharm", umeshBooks.get(0).getCategoryname());
        assertEquals("bhagawat geeta", umeshBooks.get(0).getBooks().get(0).getBookname());
        assertEquals("raj", umeshBooks.get(0).getBooks().get(0).getBooksubject());
    }
}