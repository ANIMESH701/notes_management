package com.example.restApi.service;
import com.example.restApi.model.userActivityLog;
import com.example.restApi.repository.userLogsRepository;
import org.springframework.stereotype.Service;

    @Service
    public class userLogService {

        private final userLogsRepository userLogsRepository;

        public userLogService(userLogsRepository userLogsRepository) {
            this.userLogsRepository = userLogsRepository;
        }

        public void log(String username, String action, String details) {
            userLogsRepository.save(new userActivityLog(username, action, details));
        }
}
