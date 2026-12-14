package com.gildedrose;

import java.util.ArrayList;
import java.util.List;

final class RecordingSender extends EmailSender {
    record Message(String to, String subject, String body) {}

    final List<Message> messages = new ArrayList<>();

    @Override
    public void send(String to, String subject, String body) {
        messages.add(new Message(to, subject, body));
    }
}
