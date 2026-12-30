package com.example.assignment10;

import com.example.assignment10.builder.UserProfile;
import com.example.assignment10.factory.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DesignPatternsTest {
    @Test void factoryCreatesRequestedReport() {
        assertTrue(ReportFactory.create("PDF") instanceof PdfReport);
        assertTrue(ReportFactory.create("CSV").generate("x").contains("CSV"));
    }
    @Test void builderSupportsRequiredAndOptionalFields() {
        UserProfile profile = UserProfile.builder("Asha", "asha@example.com").city("Chennai").build();
        assertEquals("Asha", profile.getName()); assertEquals("Chennai", profile.getCity()); assertNull(profile.getPhone());
    }
}
