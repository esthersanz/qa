package com.ester.demo.qa_springboot.task;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerIT {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper om;

    @Test
    void post_shouldReturn201_andReturnJsonWithIdAndTitle() throws Exception {
        CreateTaskRequest req = new CreateTaskRequest();
        req.setTitle("Tarea integración");

        mvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(om.writeValueAsString(req)))
           .andExpect(status().isCreated())
           .andExpect(jsonPath("$.id").exists())
           .andExpect(jsonPath("$.title").value("Tarea integración"));
    }
    
    
    // @NotBlank en CreateTaskRequest implica que el título no pueda contener solo espacios
    @Test
    void post_shouldReturn400_whenTitleIsBlank() throws Exception {
        CreateTaskRequest req = new CreateTaskRequest();
        req.setTitle("   ");

        mvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(om.writeValueAsString(req)))
           .andExpect(status().isBadRequest());
    }

    @Test
    void get_shouldReturnListIncludingCreatedTask() throws Exception {
        // 1) Creamos una tarea primero 
        CreateTaskRequest req = new CreateTaskRequest();
        req.setTitle("Tarea para GET");

        mvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(om.writeValueAsString(req)))
           .andExpect(status().isCreated());

        // 2) Llamamos al GET 
        MvcResult result = mvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andReturn();

        // 3) Comprobamos que la respuesta contiene el título
        String json = result.getResponse().getContentAsString();
        assertThat(json).contains("Tarea para GET");
    }
    
}
