package com.example.restApi.controller;
import com.example.restApi.model.Notes;
import com.example.restApi.repository.NoteRepository;
import com.example.restApi.service.NoteMessageSender;
import com.example.restApi.service.tokenService;
import com.example.restApi.service.userLogService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping
public class NoteController {
    @Autowired
    private NoteRepository noteRepository;
    @Autowired
    private NoteMessageSender noteMessageSender;
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private tokenService tokenService;
    @Autowired
    private userLogService userLogService;

    @Value("${spring.rabbitmq.exchange}")
    private String exchange;

    @Value("${spring.rabbitmq.routingkey}")
    private String routingKey;

    @PostMapping("/sent")
    public String sendNote(@RequestParam String msg) {
        noteMessageSender.sendNoteMessage(msg);
        return "Sent: " + msg;
    }
    //CREATE A NOTE
    //@PostMapping("/create")
    /*public Notes createNote(@RequestBody Notes note){
        note.setCreatedDate(Instant.now().toString());
        Notes savedNote= noteRepository.save(note);
        String message = " New note created with ID: " + savedNote.getId();
        noteMessageSender.sendNoteMessage(message);
        rabbitTemplate.convertAndSend(exchange, routingKey, message);
        return savedNote;
    }*/
    @PostMapping("/create")
    public ResponseEntity<?> createNote(@RequestBody Notes note,
                                        @RequestHeader("Authorization") String authHeader) {
        String username = getUsernameFromToken(authHeader);
        if (username == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or missing token");

        note.setCreatedDate(Instant.now().toString());
        note.setCreatedBy(username);
        Notes savedNote = noteRepository.save(note);

        String message = "New note created by " + username + " with ID: " + savedNote.getId();
        noteMessageSender.sendNoteMessage(message);
         rabbitTemplate.convertAndSend(exchange, routingKey, message);

        userLogService.log(username, "CREATE_NOTE", message);
        return ResponseEntity.ok(savedNote);}

// Make sure Notes entity has this field

    //READ ALL
    @GetMapping("/read")
    public List<Notes> getAllNotes(){
        return noteRepository.findAll();
    }
    //READ ONE
    @GetMapping("/readOne/{id}")
    public Notes getNotesById(@PathVariable Long id){
        return noteRepository.findById(id).orElse(null);
    }

    //UPDATE
 /*  @PutMapping("/update/{id}")
    public Notes updateNote(@PathVariable Long id,@RequestBody Notes noteDetails) {
        Notes note = noteRepository.findById(id).orElse(null);
        if (note != null) {
            note.setTitle(noteDetails.getTitle());
            note.setContent(noteDetails.getContent());
            return noteRepository.save(note);
        }
        return null;
    }
  */
    // UPDATE NOTE
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNote(@PathVariable Long id,
                                        @RequestBody Notes noteDetails,
                                        @RequestHeader("Authorization") String authHeader) {
        String username = getUsernameFromToken(authHeader);
        Notes note = noteRepository.findById(id).orElse(null);

        if (note != null) {
            note.setTitle(noteDetails.getTitle());
            note.setContent(noteDetails.getContent());
            Notes updatedNote = noteRepository.save(note);

            String message = "Note updated by " + username + " with ID: " + updatedNote.getId();
            userLogService.log(username, "UPDATE_NOTE", message);

            return ResponseEntity.ok(updatedNote);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Note not found");
    }

    //DELETE
 /*   @DeleteMapping("/delete/{id}")
    public String deleteNote(@PathVariable Long id){
        noteRepository.deleteById(id);
        //return "note deleted";
        String message = "Note with ID " + id + " deleted";
        noteMessageSender.sendNoteMessage(message);
        return " Note deleted and message sent: " + message;
    }
  */

    // DELETE NOTE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNote(@PathVariable Long id,
                                        @RequestHeader("Authorization") String authHeader) {
        String username = getUsernameFromToken(authHeader);
        if (!noteRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Note not found");
        }
        noteRepository.deleteById(id);
        String message = "Note deleted by " + username + " with ID: " + id;
        noteMessageSender.sendNoteMessage(message);
        rabbitTemplate.convertAndSend(exchange, routingKey, message);

        userLogService.log(username, "DELETE_NOTE", message);

        return ResponseEntity.ok("Note deleted successfully");
    }

   // private String getUsernameFromToken(String authHeader) {return authHeader;}


    private String getUsernameFromToken(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            return tokenService.getUsernameFromToken(token);
        }
        return null;
    }
}