package com.tolli.verse;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(1)
public class VerseDataLoader implements CommandLineRunner {

    private final VerseRepository verseRepository;

    public VerseDataLoader(VerseRepository verseRepository) {
        this.verseRepository = verseRepository;
    }

    @Override
    public void run(String... args) {
        verseRepository.save(new Verse(1, List.of(1), List.of(1), List.of(1), List.of(new Word(1, "깨어", "정신을 차리고 경게하여")), "요한복음 3:16", "하나님이 세상을 이처럼 사랑하사"));
    }
}
