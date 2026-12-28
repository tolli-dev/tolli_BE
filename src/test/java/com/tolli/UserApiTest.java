package com.tolli;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class UserApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void 토큰이_없으면_401() throws Exception {
        mockMvc.perform(get("/users/me"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void 로그인하면_내_정보를_준다() throws Exception {
        mockMvc.perform(get("/users/me")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("test-uid-001"));
    }

    @Test
    @Transactional
    void 닉네임을_바꾼다() throws Exception {
        mockMvc.perform(patch("/users/me")
                        .with(jwt().jwt(j -> j.subject("test-uid-001")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nickname\": \"새이름\"}"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/users/me")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(jsonPath("$.nickname").value("새이름"));
    }

    @Test
    void 빈_닉네임은_400() throws Exception {
        mockMvc.perform(patch("/users/me")
                        .with(jwt().jwt(j -> j.subject("test-uid-001")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nickname\": \"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Transactional
    void 회원가입한다() throws Exception {
        mockMvc.perform(post("/users")
                        .with(jwt().jwt(j -> j.subject("test-uid-new")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"nickname": "새유저", "termsAgreed": true,
                             "privacyAgreed": true, "emailMarketingAgreed": false}
                            """))
                .andExpect(status().isOk());

        mockMvc.perform(get("/users/me")
                        .with(jwt().jwt(j -> j.subject("test-uid-new"))))
                .andExpect(jsonPath("$.nickname").value("새유저"));
    }

    @Test
    void 이미_가입했으면_409() throws Exception {
        mockMvc.perform(post("/users")
                        .with(jwt().jwt(j -> j.subject("test-uid-001")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"nickname": "새유저", "termsAgreed": true,
                             "privacyAgreed": true, "emailMarketingAgreed": false}
                            """))
                .andExpect(status().isConflict());
    }

    @Test
    void 약관에_동의하지_않으면_400() throws Exception {
        mockMvc.perform(post("/users")
                        .with(jwt().jwt(j -> j.subject("test-uid-new")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"nickname": "새유저", "termsAgreed": false,
                             "privacyAgreed": true, "emailMarketingAgreed": false}
                            """))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Transactional
    void 탈퇴하면_조회되지_않는다() throws Exception {
        mockMvc.perform(delete("/users/me")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(status().isOk());

        mockMvc.perform(get("/users/me")
                        .with(jwt().jwt(j -> j.subject("test-uid-001"))))
                .andExpect(status().isNotFound());
    }
}