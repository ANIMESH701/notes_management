package com.example.restApi.repository;
import com.example.restApi.model.userActivityLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userLogsRepository extends MongoRepository<userActivityLog, String> {
}
