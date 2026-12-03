package com.example.ucs067.studentmanagement;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudentManagementApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    private String basicAuthHeader() {
        String credentials = Base64.getEncoder()
                .encodeToString("admin:admin123".getBytes(StandardCharsets.UTF_8));
        return "Basic " + credentials;
    }

    @Test
    void contextLoads() {
    }

    @Test
    void helloEndpointReturnsMessage() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, Spring Boot!"));
    }

    @Test
    void unauthenticatedRequestToProtectedEndpointReturnsUnauthorized() throws Exception {
        mockMvc.perform(get("/students"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void invalidStudentDataReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/students")
                        .header(HttpHeaders.AUTHORIZATION, basicAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"email\":\"not-an-email\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name")
                        .value("Student name is required"))
                .andExpect(jsonPath("$.email")
                        .value("Please provide a valid email address"));
    }

    @Test
    void studentAndCourseCrudLifecycleWorks() throws Exception {
        MvcResult createResult = mockMvc.perform(post("/students")
                        .header(HttpHeaders.AUTHORIZATION, basicAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Anmol Singh\",\"email\":\"anmol@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Anmol Singh"))
                .andExpect(jsonPath("$.email").value("anmol@example.com"))
                .andReturn();

        String body = createResult.getResponse().getContentAsString();
        String id = body.replaceAll(".*\"id\"\\s*:\\s*(\\d+).*", "$1");

        mockMvc.perform(get("/students/" + id)
                        .header(HttpHeaders.AUTHORIZATION, basicAuthHeader()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Anmol Singh"));

        mockMvc.perform(put("/students/" + id)
                        .header(HttpHeaders.AUTHORIZATION, basicAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Anmol Chauhan\",\"email\":\"anmol.chauhan@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Anmol Chauhan"))
                .andExpect(jsonPath("$.email").value("anmol.chauhan@example.com"));

        mockMvc.perform(post("/students/" + id + "/courses")
                        .header(HttpHeaders.AUTHORIZATION, basicAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"courseName\":\"Enterprise Java\",\"credits\":4}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.courseName").value("Enterprise Java"))
                .andExpect(jsonPath("$.credits").value(4));

        mockMvc.perform(get("/courses")
                        .header(HttpHeaders.AUTHORIZATION, basicAuthHeader()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.courseName == 'Enterprise Java')]").exists());

        mockMvc.perform(delete("/students/" + id)
                        .header(HttpHeaders.AUTHORIZATION, basicAuthHeader()))
                .andExpect(status().isOk())
                .andExpect(content().string("Student deleted successfully"));

        mockMvc.perform(get("/students/" + id)
                        .header(HttpHeaders.AUTHORIZATION, basicAuthHeader()))
                .andExpect(status().isNotFound());
    }
}
