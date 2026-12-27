package com.tolli.verse;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VerseDataLoader implements CommandLineRunner {

    private final VerseRepository verseRepository;

    public VerseDataLoader(VerseRepository verseRepository) {
        this.verseRepository = verseRepository;
    }

    @Override
    public void run(String... args) {
        verseRepository.save(new Verse(1, List.of(1), "요한복음 3:16", "하나님이 세상을 이처럼 사랑하사"));
    }
}
