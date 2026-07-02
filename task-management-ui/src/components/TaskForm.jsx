import { useState, useEffect } from "react";

export default function TaskForm({
                                     initialData = null,
                                     onSubmit,
                                     buttonText = "Create Task",
                                 }) {
    const [title, setTitle] = useState("");
    const [description, setDescription] = useState("");
    const [status, setStatus] = useState("TODO");

    useEffect(() => {
        if (initialData) {
            setTitle(initialData.title);
            setDescription(initialData.description);
            setStatus(initialData.status);
        }
    }, [initialData]);

    const handleSubmit = (e) => {
        e.preventDefault();

        onSubmit({
            title,
            description,
            status,
        });

        if (!initialData) {
            setTitle("");
            setDescription("");
            setStatus("TODO");
        }
    };

    return (
        <div className="card">
            <h2>{buttonText}</h2>

            <form onSubmit={handleSubmit}>
                <input
                    type="text"
                    placeholder="Task Title"
                    value={title}
                    onChange={(e) => setTitle(e.target.value)}
                    required
                />

                <textarea
                    placeholder="Description"
                    value={description}
                    onChange={(e) => setDescription(e.target.value)}
                />

                <select
                    value={status}
                    onChange={(e) => setStatus(e.target.value)}
                >
                    <option value="TODO">TODO</option>
                    <option value="IN_PROGRESS">IN PROGRESS</option>
                    <option value="DONE">DONE</option>
                </select>

                <button type="submit">{buttonText}</button>
            </form>
        </div>
    );
}