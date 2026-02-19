package org.example.reminders.service;


import jakarta.validation.Valid;
import org.example.reminders.model.Priority;
import org.example.reminders.model.Reminder;
import org.example.reminders.model.ReminderStatus;
import org.example.reminders.repository.ReminderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ReminderService {

    @Autowired
    private ReminderRepository reminderRepository;

    public Reminder createReminder(@Valid Reminder reminder)
    {
        reminder.setCreatedAt(LocalDateTime.now());
        return reminderRepository.save(reminder);
    }
    public Optional<Reminder> getReminderById(Long id)
    {
        return reminderRepository.findByIdAndDeletedFalse(id);
    }

    public List<Reminder> getAllReminders(String status, String priority, LocalDateTime dueBefore) {
        ReminderStatus reminderStatus = status != null ? ReminderStatus.valueOf(status) : null;
        Priority reminderPriority = priority != null ? Priority.valueOf(priority) : null;
        return reminderRepository.findByStatusAndPriorityAndDueAtBefore(reminderStatus, reminderPriority, dueBefore);
    }

    public Reminder updateReminder(Long id, @Valid Reminder updatedReminder) {
        Reminder reminder = reminderRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Reminder not found"));
        reminder.setTitle(updatedReminder.getTitle());
        reminder.setDescription(updatedReminder.getDescription());
        reminder.setDueAt(updatedReminder.getDueAt());
        reminder.setPriority(updatedReminder.getPriority());
        reminder.setUpdatedAt(LocalDateTime.now());  // Update timestamp
        return reminderRepository.save(reminder);
    }

    public void markReminderAsCompleted(Long id) {
        Reminder reminder = reminderRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Reminder not found"));
        if (reminder.getStatus() == ReminderStatus.COMPLETED) {
            throw new IllegalStateException("Reminder already completed");
        }
        reminder.setStatus(ReminderStatus.COMPLETED);
        reminderRepository.save(reminder);
    }

    public void deleteReminder(Long id) {
        Reminder reminder = reminderRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Reminder not found"));
        reminder.setDeleted(true);
        reminderRepository.save(reminder);
    }
}
