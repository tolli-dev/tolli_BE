package com.tolli.studyCompletion;

import com.tolli.verse.VerseService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudyCompletionController {

    private final StudyCompletionService studyCompletionService;

    public StudyCompletionController(StudyCompletionService studyCompletionService) {
        this.studyCompletionService = studyCompletionService;
    }

    @GetMapping("/studycompletion/today/count")
    public long getTodayCount() {
        return studyCompletionService.getTodayCount();
    }

    @GetMapping("/studycompletion/me")
    public List<StudyCompletionResponse> getMyCompletions(@AuthenticationPrincipal Jwt jwt) {
        return studyCompletionService.getMyCompletions(jwt.getSubject()).stream().map(StudyCompletionResponse::from).toList();
    }

    @GetMapping("/studycompletion/current")
    public CurrentVerseResponse getMyCurrentVerse(@AuthenticationPrincipal Jwt jwt) {
        return studyCompletionService.getMyCurrentVerse(jwt.getSubject());
    }
}
