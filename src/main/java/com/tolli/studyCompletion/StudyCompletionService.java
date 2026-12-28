package com.tolli.studyCompletion;

import org.springframework.stereotype.Service;

@Service
public class StudyCompletionService {

    private final StudyCompletionRepository studyCompletionRepository;

    public StudyCompletionService(StudyCompletionRepository studyCompletionRepository) {
        this.studyCompletionRepository = studyCompletionRepository;
    }

    public StudyCompletion getToday() {
        return studyCompletionRepository.findAll().getFirst();
    }
}
