package org.project.service;


import org.project.entity.message;
import org.project.entity.user;
import org.project.repository.userRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class chatService {
    private final userRepository userOfRepository;
    private final List<message> messages = new ArrayList<>();

    public chatService(userRepository userOfRepository) {
        this.userOfRepository = userOfRepository;
    }

    public boolean sendMessage(String senderUsername, String recipientUsername, String content) {
        Optional<user> sender = userOfRepository.findByUsername(senderUsername);
        Optional<user> recipient = userOfRepository.findByUsername(recipientUsername);

        if (sender.isEmpty() || recipient.isEmpty()) {
            return false;
        }
        message message = new message(senderUsername, recipientUsername, content);
        messages.add(message);
        return true;
    }

    public List<message> getMessagesBetween(String userA, String userB) {
        List<message> list = new ArrayList<>();
        for (message m : messages) {
            boolean between = (m.getSenderUsername().equalsIgnoreCase(userA) && m.getRecipientUsername().equalsIgnoreCase(userB))
                    || (m.getSenderUsername().equalsIgnoreCase(userB) && m.getRecipientUsername().equalsIgnoreCase(userA));
            if (between) list.add(m);
        }
        return Collections.unmodifiableList(list);
    }

    public synchronized List<message> getAllMessages() {
        return Collections.unmodifiableList(new ArrayList<>(messages));
    }
}
