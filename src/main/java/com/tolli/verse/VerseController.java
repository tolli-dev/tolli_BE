package com.tolli.verse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VerseController {

    private final VerseService verseService;

    public VerseController(VerseService verseService) {
        this.verseService = verseService;
    }

    @GetMapping("/verses/{id}")
    public Verse getVerse(@PathVariable Integer id) {
        return verseService.getVerse(id);
    }
}
