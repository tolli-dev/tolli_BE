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

import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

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

    @Test
    @Transactional
    void 북마크를_추가한다() throws Exception {
        // 이미 있는 1번을 지우고 다시 추가
        mockMvc.perform(delete("/bookmarks/1")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(status().isOk());

        mockMvc.perform(post("/bookmarks")
                        .with(jwt().jwt(j -> j.subject("test-uid-001")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"verseId\": 1}"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/bookmarks")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(jsonPath("$[0].verse.id").value(1));
    }

    @Test
    void 이미_북마크한_구절은_409() throws Exception {
        mockMvc.perform(post("/bookmarks")
                        .with(jwt().jwt(j -> j.subject("test-uid-001")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"verseId\": 1}"))
                .andExpect(status().isConflict());
    }

    @Test
    void 없는_구절은_404() throws Exception {
        mockMvc.perform(post("/bookmarks")
                        .with(jwt().jwt(j -> j.subject("test-uid-001")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"verseId\": 999}"))
                .andExpect(status().isNotFound());
    }
}