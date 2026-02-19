import React from "react";
import ReminderItem from "./ReminderItem";

function ReminderList({ reminders, onUpdate, onDelete, onComplete }) {
  return (
    <ul>
      {reminders.map((rem) => (
        <ReminderItem
          key={rem.id}
          reminder={rem}
          onUpdate={onUpdate}
          onDelete={onDelete}
          onComplete={onComplete}
        />
      ))}
    </ul>
  );
}

export default ReminderList;
