package org.example.reminders.repository;

import org.example.reminders.model.Priority;
import org.example.reminders.model.Reminder;
import org.example.reminders.model.ReminderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ReminderRepository extends JpaRepository<Reminder, Long> {
    List<Reminder> findByStatusAndPriorityAndDueAtBefore (ReminderStatus status, Priority priority, LocalDateTime dueBefore);
    Optional<Reminder> findByIdAndDeletedFalse(Long id);
}
