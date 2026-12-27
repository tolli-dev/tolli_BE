package com.tolli.verse;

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
    private Integer id;

    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<Integer> maskedStep2;

    private String reference;
    private String fullText;

    protected Verse() {}

    public Verse(Integer id, List<Integer> maskedStep2, String reference, String fullText) {
        this.id = id;
        this.maskedStep2 = maskedStep2;
        this.reference = reference;
        this.fullText = fullText;
    }

    public Integer getId() {
        return id;
    }

    public List<Integer> getMaskedStep2() {
        return maskedStep2;
    }

    public String getReference() {
        return reference;
    }

    public String getFullText() {
        return fullText;
    }
}
