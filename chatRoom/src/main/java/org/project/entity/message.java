package org.project.entity;

import java.time.Instant;

public final class message {
    private final String senderUsername;
    private final String recipientUsername;
    private final String content;
    private final Instant timestamp;

    public message(String senderUsername, String recipientUsername, String content) {
        if (senderUsername == null || recipientUsername == null || content == null) {
            throw new IllegalArgumentException("Remetente, destinatário e conteúdo são obrigatórios.");
        }
        this.senderUsername = senderUsername;
        this.recipientUsername = recipientUsername;
        this.content = content.trim();
        this.timestamp = Instant.now();
    }

    public message(String senderUsername, String recipientUsername, String content, Instant timestamp) {
        this.senderUsername = senderUsername;
        this.recipientUsername = recipientUsername;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getSenderUsername() {
        return senderUsername;
    }

    public String getRecipientUsername() {
        return recipientUsername;
    }

    public String getContent() {
        return content;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + senderUsername + " -> " + recipientUsername + ": " + content;
    }
}
