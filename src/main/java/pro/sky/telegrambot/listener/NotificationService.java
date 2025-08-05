package pro.sky.telegrambot.listener;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.repository.NotificationTaskRepository;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationTaskRepository repository;
    private final TelegramBot telegramBot;

    public NotificationService(NotificationTaskRepository repository, TelegramBot telegramBot) {
        this.repository = repository;
        this.telegramBot = telegramBot;
    }

    @Scheduled(cron = "0 0/1 * * * *")
    public void checkAndSendNotification() {
        LocalDateTime now = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);

        List<NotificationTask> tasks = repository.findByNotificationTime(now.minusSeconds(5), now.plusSeconds(5));

        tasks.forEach(task -> {
            try {
                SendMessage message = new SendMessage(task.getIdChat(), "Напоминание: " + task.getMessageText());
                telegramBot.execute(message);
            } catch (Exception e) {
                repository.save(task);
            }
        });
    }
}
