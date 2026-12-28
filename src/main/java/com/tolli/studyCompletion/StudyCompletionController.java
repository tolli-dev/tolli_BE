package com.tolli.studyCompletion;

import com.tolli.verse.VerseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudyCompletionController {

    private final StudyCompletionService studyCompletionService;

    public StudyCompletionController(StudyCompletionService studyCompletionService) {
        this.studyCompletionService = studyCompletionService;
    }

    @GetMapping("/studycompletion")
    public StudyCompletion today() {
        return studyCompletionService.getToday();
    }

    @GetMapping("/studycompletion/today/count")
    public long getTodayCount() {
        return studyCompletionService.getTodayCount();
    }
}
