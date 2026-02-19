import React, { useState } from "react";

function ReminderEditForm({ reminder, onSave, onCancel }) {
  const [title, setTitle] = useState(reminder.title);
  const [description, setDescription] = useState(reminder.description);

  const handleSubmit = (e) => {
    e.preventDefault();
    onSave({
      ...reminder,
      title,
      description,
      updatedAt: new Date().toISOString(),
    });
  };

  return (
    <form onSubmit={handleSubmit}>
      <input value={title} onChange={(e) => setTitle(e.target.value)} />
      <input value={description} onChange={(e) => setDescription(e.target.value)} />
      <button type="submit">Save</button>
      <button type="button" onClick={onCancel}>Cancel</button>
    </form>
  );
}

export default ReminderEditForm;
