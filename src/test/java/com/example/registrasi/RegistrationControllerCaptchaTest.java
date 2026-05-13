package com.example.registrasi;

import com.example.registrasi.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class RegistrationControllerCaptchaTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Test
    void shouldRejectWrongCaptcha() throws Exception {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("captcha", "ABC123");

        mockMvc.perform(post("/register")
                .session(session)
                .param("name", "Valid Name")
                .param("nim", "1234567890")
                .param("email", "test@example.com")
                .param("phoneNumber", "+12345678901")
                .param("dateOfBirth", LocalDate.now().minusYears(20).toString())
                .param("address", "123 Main Street, Springfield")
                .param("status", "Pending")
                .param("captcha", "wrong")
                .with(csrf()))
            .andExpect(status().isOk())
            .andExpect(view().name("register"))
            .andExpect(model().attributeExists("captchaError"));
    }
}
