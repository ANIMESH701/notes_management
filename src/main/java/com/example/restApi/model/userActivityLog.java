package com.example.restApi.model;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;


@Document(collection = "user_activity_logs")
@Data
public class  userActivityLog {

        @Id
        private String id;
        private String username;
        private String action;
        private String details;
        private Instant timestamp;

        public userActivityLog(String username, String action, String details) {
            this.username = username;
            this.action = action;
            this.details = details;
            this.timestamp = Instant.now();
        }
}
