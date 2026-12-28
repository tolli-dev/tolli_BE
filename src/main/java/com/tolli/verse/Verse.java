package com.tolli.verse;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.List;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "verses")
public class Verse {

    @Id
    @Column(nullable = false)
    private Integer id;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(nullable = false)
    private List<Integer> maskedStep2;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(nullable = false)
    private List<Integer> maskedStep3;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(nullable = false)
    private List<Integer> maskedStep4;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false)
    private List<Word> words;

    @Column(nullable = false, length = 100)
    private String reference;

    @Column(nullable = false, columnDefinition = "text")
    private String fullText;

    protected Verse() {}

    public Verse(Integer id, List<Integer> maskedStep2, List<Integer> maskedStep3, List<Integer> maskedStep4, List<Word> words, String reference, String fullText) {
        this.id = id;
        this.maskedStep2 = maskedStep2;
        this.maskedStep3 = maskedStep3;
        this.maskedStep4 = maskedStep4;
        this.words = words;
        this.reference = reference;
        this.fullText = fullText;
    }

    public Integer getId() {
        return id;
    }

    public List<Integer> getMaskedStep2() {
        return maskedStep2;
    }

    public List<Integer> getMaskedStep3() {
        return maskedStep3;
    }

    public List<Integer> getMaskedStep4() {
        return maskedStep4;
    }

    public List<Word> getWords() {
        return words;
    }

    public String getReference() {
        return reference;
    }

    public String getFullText() {
        return fullText;
    }
}
