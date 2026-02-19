import React, { useState } from "react";
import ReminderEditForm from "./ReminderEditForm";

function ReminderItem({ reminder, onUpdate, onDelete, onComplete }) {
  const [isEditing, setIsEditing] = useState(false);

  const handleEdit = (updatedReminder) => {
    onUpdate(reminder.id, updatedReminder);
    setIsEditing(false);
  };

  return (
    <li>
      {isEditing ? (
        <ReminderEditForm reminder={reminder} onSave={handleEdit} onCancel={() => setIsEditing(false)} />
      ) : (
        <>
          <strong>{reminder.title}</strong> - {reminder.description} ({reminder.status})
          <button onClick={() => setIsEditing(true)}>Edit</button>
          <button onClick={() => onDelete(reminder.id)}>Delete</button>
          <button onClick={() => onComplete(reminder.id)}>Complete</button>
        </>
      )}
    </li>
  );
}

export default ReminderItem;
