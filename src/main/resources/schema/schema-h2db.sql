CREATE TABLE SPRING_AI_CHAT_MEMORY (
                                       conversation_id VARCHAR(36) NOT NULL,
                                       content LONGVARCHAR NOT NULL,
                                       type VARCHAR(10) NOT NULL,
                                       "timestamp" TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL
);

