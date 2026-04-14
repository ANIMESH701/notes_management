package com.example.restApi.model;
import jakarta.persistence.*;
import lombok.*;

@Data
    @Setter
    @Getter
    @Entity
    @Table(name = "Note")
    @NoArgsConstructor
    @AllArgsConstructor
    public class Notes {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "ID")
        private Long id;
        @Column(name = "title")
        private String title;
        @Column(name = "content")
        private String content;
        @Column(name="message")
        private String Message;
        @Column(name = "sender")
        private String sender;
        @Column(name="CreatedDate")
        //private LocalDateTime createdDate= LocalDateTime.now(ZoneOffset.UTC);
         private String createdDate;

        //private class Message(){
    @Column(name="USERNAME")
         private String username;

    public void setCreatedBy(String username) {
        this.username = username;
    }
}
