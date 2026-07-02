import { useEffect, useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";
import TaskForm from "../components/TaskForm";

export default function Dashboard() {
    const [tasks, setTasks] = useState([]);
    const [message, setMessage] = useState("");
    const [editingTask, setEditingTask] = useState(null);
    const { user } = useAuth();

    const loadTasks = async () => {
        const res = await api.get("/tasks");
        setTasks(res.data);
    };

    useEffect(() => {
        loadTasks().catch((err) => {
            setMessage(err.response?.data?.message || "Failed to load tasks");
        });
    }, []);

    const createTask = async (task) => {
        try {
            await api.post("/tasks", task);
            setMessage("Task created successfully");
            loadTasks();
        } catch (err) {
            setMessage(err.response?.data?.message || "Create failed");
        }
    };

    const updateTask = async (task) => {
        try {
            await api.put(`/tasks/${editingTask.id}`, task);
            setEditingTask(null);
            setMessage("Task updated successfully");
            loadTasks();
        } catch (err) {
            setMessage(err.response?.data?.message || "Update failed");
        }
    };

    const deleteTask = async (id) => {
        try {
            await api.delete(`/tasks/${id}`);
            setMessage("Task deleted successfully");
            loadTasks();
        } catch (err) {
            setMessage(err.response?.data?.message || "Delete failed");
        }
    };

    return (
        <div className="page">
            <div className="card">
                <h2>Dashboard</h2>
                <p>Welcome, {user?.name}</p>
                <p>Role: {user?.role}</p>
                {message && <p className="success">{message}</p>}
            </div>

            {editingTask ? (
                <TaskForm
                    initialData={editingTask}
                    buttonText="Update Task"
                    onSubmit={updateTask}
                />
            ) : (
                <TaskForm buttonText="Create Task" onSubmit={createTask} />
            )}

            <div className="card">
                <h3>My Tasks</h3>
                {tasks.length === 0 ? (
                    <p>No tasks found</p>
                ) : (
                    tasks.map((task) => (
                        <div key={task.id} className="task-item">
                            <h4>{task.title}</h4>
                            <p>{task.description}</p>
                            <p>Status: {task.status}</p>
                            <small>Owner: {task.ownerName}</small>
                            <div className="actions">
                                <button onClick={() => setEditingTask(task)}>Edit</button>
                                <button onClick={() => deleteTask(task.id)}>Delete</button>
                            </div>
                        </div>
                    ))
                )}
            </div>
        </div>
    );
}