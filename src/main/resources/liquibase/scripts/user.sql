-- liquibase formatted sql

-- changeset userBot:1
CREATE TABLE notification_task
(
    id SERIAL PRIMARY KEY,
    chat_id BIGINT NOT NULL,
    message_text VARCHAR(1000) NOT NULL,
    notification_time TIMESTAMP NOT NULL
);
