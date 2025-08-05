package pro.sky.telegrambot.parser;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DateTimeParser {
    private static final String DATE_TIME_PATTERN = "\\d{2}\\.\\d{2}\\.\\d{4} \\d{2}:\\d{2}";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public static ParsedData parse(String text) throws IllegalArgumentException {
        Pattern pattern = Pattern.compile("^(" + DATE_TIME_PATTERN + ") (.+)$");
        Matcher matcher = pattern.matcher(text);

        if (!matcher.find()) {
            throw new IllegalArgumentException("Неправильный формат. Пример: 01.01.2025 20:00 Сделать домашку");
        }
        try {
            LocalDateTime dateTime = LocalDateTime.parse(matcher.group(1), FORMATTER);
            String reminderText = matcher.group(2);

            if (dateTime.isBefore(LocalDateTime.now())) {
                throw new IllegalArgumentException("Укажите дату в будущем!");
            }

            return new ParsedData(dateTime, reminderText);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Некорректная дата. Используйте формат: ДД.ММ.ГГГГ ЧЧ:ММ");
        }
    }
}
