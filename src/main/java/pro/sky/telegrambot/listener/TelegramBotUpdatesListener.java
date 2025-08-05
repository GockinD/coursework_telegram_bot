package pro.sky.telegrambot.listener;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.TelegramException;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.SendMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.parser.DateTimeParser;
import pro.sky.telegrambot.parser.ParsedData;
import pro.sky.telegrambot.repository.NotificationTaskRepository;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class TelegramBotUpdatesListener implements UpdatesListener {

    private Logger logger = LoggerFactory.getLogger(TelegramBotUpdatesListener.class);
    private final NotificationTaskRepository repository;

    public TelegramBotUpdatesListener(NotificationTaskRepository repository) {
        this.repository = repository;
    }

    @Autowired
    private TelegramBot telegramBot;

    @PostConstruct
    public void init() {
        telegramBot.setUpdatesListener(this);
    }

    @Override
    public int process(List<Update> updates) {
        updates.forEach(update -> {
            logger.info("Processing update: {}", update);
            if(update.message()!=null
                    && update.message().text()!= null
                    && update.message().text().equals("/start")){
                SendMessage message = new SendMessage(update.message().chat().id().toString(), "Привет! Я твоя личная напоминалка.");

                telegramBot.execute(message);
            }
            if (update.message() != null
                    && update.message().text() != null
                    && !update.message().text().equals("/start")) {
                String text = update.message().text();
                long chatId = update.message().chat().id();

                try {
                    ParsedData parserData = DateTimeParser.parse(text);
                    NotificationTask task = new NotificationTask(chatId, parserData.getText(), parserData.getDateTime());
                    repository.save(task);

                    SendMessage response = new SendMessage(chatId, "Напоминание создано!");
                    telegramBot.execute(response);
                } catch (IllegalArgumentException e) {
                    SendMessage error = new SendMessage(chatId, "Ошибка: " + e.getMessage());
                    telegramBot.execute(error);
                }
            }
        });
        return CONFIRMED_UPDATES_ALL;
    }
}
