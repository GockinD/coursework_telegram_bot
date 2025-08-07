package pro.sky.telegrambot.parser;

import java.time.LocalDateTime;

public class ParsedData {
    private final LocalDateTime dateTime;
    private final String text;

    public ParsedData(LocalDateTime dateTime, String text) {
        this.dateTime = dateTime;
        this.text = text;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getText() {
        return text;
    }
}
