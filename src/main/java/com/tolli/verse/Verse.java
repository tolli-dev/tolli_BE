package com.tolli.verse;

import jakarta.persistence.*;

@Entity
public class Verse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;
    private String text;

    protected Verse() {}

    public Verse(String reference, String text) {
        this.reference = reference;
        this.text = text;
    }

    public Long getId() {
        return id;
    }

    public String getReference() {
        return reference;
    }

    public String getText() {
        return text;
    }
}
