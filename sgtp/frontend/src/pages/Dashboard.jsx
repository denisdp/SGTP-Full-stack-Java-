import { useEffect, useState } from "react";
import api from "../services/api";

function Dashboard(){
    const [project, setProjects] = useState([]);

    useEffect(() => {
        api.get("/projects")
            .then(res => {
                setProjects(res.data);
            });
    }, []);

    return (
        <div>
            <h1>Dashboard</h1>
            <h2>Projects</h2>
            <ul>
                {setProjects.map((p, index) => (
                    <li key={index}>
                        {p.description} - {p.createdAt}
                    </li>
                ))}
            </ul>
        </div>
    );
}

export default Dashboard;