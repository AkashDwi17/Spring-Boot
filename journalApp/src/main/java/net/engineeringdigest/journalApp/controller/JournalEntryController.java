package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.JournalApplication;
import net.engineeringdigest.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.*;


@RestController
@RequestMapping ("/journal")

// Add Mapping in complete class then route will become /journal/abc
public class JournalEntryController {
    private Map <Long, JournalEntry> JournalEntries = new HashMap<>();

    // Get Request
    @GetMapping
    public List<JournalEntry> getAll() {
        return new ArrayList<>(JournalEntries.values());
    }

    // Post Request

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry){
        JournalEntries.put(myEntry.getId(), myEntry);
        return true;
    }
}
