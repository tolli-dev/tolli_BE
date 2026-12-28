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

import com.tolli.studyCompletion.StudyCompletionRepository;
import org.springframework.http.MediaType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class StudyCompletionApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudyCompletionRepository studyCompletionRepository;

    @Test
    void 학습_완료를_저장한다() throws Exception {
        long before = studyCompletionRepository.count();

        mockMvc.perform(post("/studycompletion")
                        .with(jwt().jwt(j -> j.subject("test-uid-001")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"verseId\": 1}"))
                .andExpect(status().isOk());

        assertEquals(before + 1, studyCompletionRepository.count());
    }

    @Test
    void 없는_구절이면_404() throws Exception {
        mockMvc.perform(post("/studycompletion")
                        .with(jwt().jwt(j -> j.subject("test-uid-001")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"verseId\": 999}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void 토큰이_없으면_401() throws Exception {
        mockMvc.perform(get("/studycompletion/me"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void 내_학습_기록을_준다() throws Exception {
        mockMvc.perform(get("/studycompletion/me")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].verse.id").value(1))
                .andExpect(jsonPath("$[0].user").doesNotExist());
    }

    @Test
    void 다른_사람에게는_보이지_않는다() throws Exception {
        mockMvc.perform(get("/studycompletion/me")
                        .with(jwt().jwt(j -> j.subject("other-uid"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void 오늘의_구절을_준다() throws Exception {
        mockMvc.perform(get("/studycompletion/current")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.todayCompletion[0].verse.id").value(1))
                .andExpect(jsonPath("$.lastCompletion[0].verse.id").value(1));
    }

    @Test
    void 기록이_없으면_빈_목록() throws Exception {
        mockMvc.perform(get("/studycompletion/current")
                        .with(jwt().jwt(j -> j.subject("other-uid"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.todayCompletion").isEmpty())
                .andExpect(jsonPath("$.lastCompletion").isEmpty());
    }
}