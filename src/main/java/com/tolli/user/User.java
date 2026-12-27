package com.tolli.user;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "users")
public class User {

    @Id
    private String id;

    private String nickname;
    private Instant termsAgreedAt;
    private Instant privacyAgreedAt;
    private Boolean emailMarketingAgreed;
    private Instant emailMarketingAgreedAt;
    private Instant createdAt;

    protected User() {}

    public User(String id, String nickname, Instant termsAgreedAt, Instant privacyAgreedAt, Boolean emailMarketingAgreed, Instant emailMarketingAgreedAt, Instant createdAt) {
        this.id = id;
        this.nickname = nickname;
        this.termsAgreedAt = termsAgreedAt;
        this.privacyAgreedAt = privacyAgreedAt;
        this.emailMarketingAgreed = emailMarketingAgreed;
        this.emailMarketingAgreedAt = emailMarketingAgreedAt;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }

    public Instant getTermsAgreedAt() {
        return termsAgreedAt;
    }

    public Instant getPrivacyAgreedAt() {
        return privacyAgreedAt;
    }

    public Boolean getEmailMarketingAgreed() {
        return emailMarketingAgreed;
    }

    public Instant getEmailMarketingAgreedAt() {
        return emailMarketingAgreedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
