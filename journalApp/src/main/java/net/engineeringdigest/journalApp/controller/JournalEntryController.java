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

    // Get By id
    @GetMapping("id/{myId}")
    public JournalEntry getJournalEntryById (@PathVariable Long myId){
        return JournalEntries.get(myId);
    }

    // Delete By id
    @DeleteMapping("id/{myId}")
    public JournalEntry deleteJournalEntryById(@PathVariable Long myId){
        return JournalEntries.remove(myId);
    }

    // Update
    @PutMapping("/id/{id}")
    public JournalEntry updateJournalById (@PathVariable Long id, @RequestBody JournalEntry myEntry){
        return JournalEntries.put(id, myEntry);
    }

}
