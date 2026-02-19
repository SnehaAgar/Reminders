import React, { useEffect, useState } from "react";
import { getReminders, createReminder, updateReminder, deleteReminder, completeReminder } from "./api";
import ReminderList from "./ReminderList";
import ReminderForm from "./ReminderForm";

function App() {
  const [reminders, setReminders] = useState([]);

  useEffect(() => {
    loadReminders();
  }, []);

  const loadReminders = async () => {
    const res = await getReminders();
    setReminders(res.data);
  };

  const handleAddReminder = async (reminder) => {
    await createReminder(reminder);
    loadReminders();
  };

  const handleUpdateReminder = async (id, updatedReminder) => {
    await updateReminder(id, updatedReminder);
    loadReminders();
  };

  const handleDeleteReminder = async (id) => {
    await deleteReminder(id);
    loadReminders();
  };

  const handleCompleteReminder = async (id) => {
    await completeReminder(id);
    loadReminders();
  };

  return (
    <div style={{ padding: "20px" }}>
      <h1>Reminder System</h1>
      <ReminderForm onAdd={handleAddReminder} />
      <ReminderList
        reminders={reminders}
        onUpdate={handleUpdateReminder}
        onDelete={handleDeleteReminder}
        onComplete={handleCompleteReminder}
      />
    </div>
  );
}

export default App;
