package com.tolli.verse;

import org.springframework.stereotype.Service;

@Service
public class VerseService {

    private final VerseRepository verseRepository;

    public VerseService(VerseRepository verseRepository) {
        this.verseRepository = verseRepository;
    }

    public Verse getToday() {
        return verseRepository.findById(1L).orElseThrow();
    }
}
