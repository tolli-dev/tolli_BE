package com.tolli;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class BookmarkApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void 내_북마크를_준다() throws Exception {
        mockMvc.perform(get("/bookmarks")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].verse.id").value(1));
    }

    @Test
    void 다른_사람에게는_보이지_않는다() throws Exception {
        mockMvc.perform(get("/bookmarks")
                        .with(jwt().jwt(j -> j.subject("other-uid"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    @Transactional
    void 내_북마크를_지운다() throws Exception {
        mockMvc.perform(delete("/bookmarks/1")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(status().isOk());

        mockMvc.perform(get("/bookmarks")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(jsonPath("$").isEmpty());
    }
}