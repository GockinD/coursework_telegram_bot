package pro.sky.telegrambot.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "notification_task")
public class NotificationTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "chat_id", columnDefinition = "BIGINT")
    private Long idChat;

    @Column(name = "message_text")
    private String messageText;

    @Column(name = "notification_time")
    private LocalDateTime notificationTime;

    public NotificationTask() {
    }

    public NotificationTask(Long idChat, String notificationTask, LocalDateTime dateAndTimeSending) {
        this.idChat = idChat;
        this.messageText = notificationTask;
        this.notificationTime = dateAndTimeSending;
    }

    public Long getId() {
        return id;
    }

    public Long getIdChat() {
        return idChat;
    }

    public void setIdChat(Long idChat) {
        this.idChat = idChat;
    }

    public String getMessageText() {
        return messageText;
    }

    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }

    public LocalDateTime getNotificationTime() {
        return notificationTime;
    }

    public void setNotificationTime(LocalDateTime notificationTime) {
        this.notificationTime = notificationTime;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        NotificationTask that = (NotificationTask) o;
        return Objects.equals(id, that.id) && Objects.equals(idChat, that.idChat) && Objects.equals(messageText, that.messageText) && Objects.equals(notificationTime, that.notificationTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, idChat, messageText, notificationTime);
    }

    @Override
    public String toString() {
        return "NotificationTask{" +
                "id=" + id +
                ", idChat=" + idChat +
                ", notificationTask='" + messageText + '\'' +
                ", dateAndTimeSending=" + notificationTime +
                '}';
    }
}
