import axios from "axios";

const API_URL = "http://localhost:8081/api/reminders";

export const getReminders = () => axios.get(API_URL);
export const getReminderById = (id) => axios.get(`${API_URL}/${id}`);
export const createReminder = (reminder) => axios.post(API_URL, reminder);
export const updateReminder = (id, reminder) => axios.put(`${API_URL}/${id}`, reminder);
export const completeReminder = (id) => axios.patch(`${API_URL}/${id}/complete`);
export const deleteReminder = (id) => axios.delete(`${API_URL}/${id}`);
