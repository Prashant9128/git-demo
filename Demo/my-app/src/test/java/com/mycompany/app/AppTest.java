package com.mycompany.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {
    @Test
    public void testAppExists() {
        assertNotNull(new App(), "App instance should not be null");
    }

    @Test
    public void testMainMethod() {
        // This just verifies the main method exists and can be called
        String[] args = {};
        assertDoesNotThrow(() -> App.main(args), "Main method should not throw an exception");
    }
}
