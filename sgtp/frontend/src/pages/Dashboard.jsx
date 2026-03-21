import { useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";

function Dashboard(){
    const [projects, setProjects] = useState([]);
    const loadProjects = () => {
        const token = localStorage.getItem("token");

        fetch("http://localhost:8080/api/projects", {
            headers:{
                Authorization: "Bearer " + token,
            },
        })
            .then(res => res.json())
            .then(data => setProjects(data));
    };

    useEffect(() => {
        const token = localStorage.getItem("token");
        if(!token){
            navigate("/");
        } else {
            loadProjects();
        }
    }, []);

    const createProject = () => {
        const token = localStorage.getItem("token");

        fetch("http://localhost:8080/api/projects", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                Authorization: "Bearer " + token,
            },
            body: JSON.stringify({
                name: "Nuevo proyecto",
                description: "Creado desde el dashboard",
            }),
        }).then(() => loadProjects());
    };

    const logout = () => {
        localStorage.removeItem("token");
        window.location.href = "/";
    };

    return (
        <div>
            <h1>Dashboard</h1>

            <button onClick={logout}>Logout</button>
            <button onClick={createProject}>Crear proyecto</button>

            {projects.map((p, i) => (
                <div key={i}>
                    <h3>{p.name}</h3>
                    <p>{p.description}</p>
                </div>
            ))}
        </div>
    );
}

export default Dashboard;