package com.example.restApi.service;
import com.example.restApi.model.Notes;
import com.example.restApi.repository.NoteRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NoteService {
    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private NoteMessageSender noteMessageSender;}

   /*public Notes createNote(Notes notes){
        Notes savedNote=noteRepository.save(notes);

        noteMessageSender.sendNoteMessage("New note created"+savedNote.getTitle());
        return savedNote;
    }
    public List<Notes> getAllNotes(){
        return noteRepository.findAll();
    }

}



    */



