
package com.jfs57.auth_service.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GlobalExceptionHandlerTest {

    private MockMvc mockMvc;
    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();

        mockMvc = MockMvcBuilders.standaloneSetup(new TestController())
                .setControllerAdvice(handler)
                .build();
    }

    // 1. Duplicate email exception

    @Test
    void shouldHandleDuplicateEmailException() throws Exception {

        mockMvc.perform(get("/test/duplicate"))
                .andExpect(status().isConflict())
                .andExpect(result -> {
                    assertEquals(
                            "Duplicate Email",
                            result.getResponse().getContentAsString()
                                    .contains("Duplicate Email")
                                    ? "Duplicate Email" : ""
                    );
                });
    }

    // 2. Invalid credentials exception

    @Test
    void shouldHandleInvalidCredentialsException() throws Exception {

        mockMvc.perform(get("/test/credentials"))
                .andExpect(status().isUnauthorized())
                .andExpect(result ->
                        assertTrue(result.getResponse()
                                .getContentAsString()
                                .contains("Authentication Failed"))
                );
    }

    // 3. Invalid registration role exception

    @Test
    void shouldHandleInvalidRegistrationRoleException() throws Exception {

        mockMvc.perform(get("/test/role"))
                .andExpect(status().isBadRequest())
                .andExpect(result ->
                        assertTrue(result.getResponse()
                                .getContentAsString()
                                .contains("Invalid Registration Role"))
                );
    }

    // 4. Validation exception with field error

    @Test
    void shouldHandleValidationException() {

        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new Object(), "request");

        bindingResult.addError(
                new FieldError(
                        "request",
                        "email",
                        "Email is required"
                )
        );

        MethodArgumentNotValidException exception =
                new MethodArgumentNotValidException(null, bindingResult);

        var response = handler.handleValidation(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Validation Failed", response.getBody().getTitle());
        assertEquals("Email is required", response.getBody().getDetail());
    }

    // 5. Validation exception without field errors

    @Test
    void shouldReturnDefaultMessageWhenNoFieldErrorsExist() {

        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new Object(), "request");

        MethodArgumentNotValidException exception =
                new MethodArgumentNotValidException(null, bindingResult);

        var response = handler.handleValidation(exception);

        assertEquals("Invalid request", response.getBody().getDetail());
    }


    // Test-only controller to trigger exceptions

@org.springframework.web.bind.annotation.RestController
static class TestController {
        @org.springframework.web.bind.annotation.GetMapping("/test/duplicate")
        public void duplicate() {
            throw new DuplicateEmailException("Email already exists");
        }

        @org.springframework.web.bind.annotation.GetMapping("/test/credentials")
        public void credentials() {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        @org.springframework.web.bind.annotation.GetMapping("/test/role")
        public void role() {
            throw new InvalidRegistrationRoleException("Invalid registration role");
        }
    }
}
