package org.example.reminders.controller;

import jakarta.validation.Valid;
import org.example.reminders.model.Reminder;
import org.example.reminders.service.ReminderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/reminders")
public class ReminderController {
    @Autowired
    private ReminderService reminderService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Reminder createReminder (@RequestBody @Valid Reminder reminder)
    {
        return reminderService.createReminder(reminder);
    }

    @GetMapping("/{id}")
    public Reminder getReminderById(@PathVariable Long id)
    {
        return reminderService.getReminderById(id).orElseThrow(()->new IllegalArgumentException("Reminder not found"));
    }

    @GetMapping
    public List<Reminder> getAllReminders(@RequestParam(required = false) String status , @RequestParam (required = false) String priority, @RequestParam(required = false)LocalDateTime dueBefore){
        return reminderService.getAllReminders(status, priority, dueBefore);

    }
    @PutMapping("/{id}")
    public Reminder updateReminder(@PathVariable Long id, @RequestBody @Valid Reminder reminder)
    {
        return reminderService.updateReminder(id,reminder);
    }
    @PatchMapping("/{id}/complete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReminder(@PathVariable Long id)
    {
        reminderService.deleteReminder(id);
    }
}
