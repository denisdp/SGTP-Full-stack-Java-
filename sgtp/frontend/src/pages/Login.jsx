import { useState } from "react";
import { useNavigate } from "react-router-dom";

function Login() {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const navigate = useNavigate();

    const handleLogin =  () => {
        console.log("LOGIN: ", username, password);
        fetch("http://localhost:8080/api/auth/login", {
            method: "POST",
            headers: {
                "Content-Type": "aplication/json",
            },
            body: JSON.stringify({ 
                username: username.trim(),
                password: password.trim()
            }),
        })
            .then(res => {
                console.log("RESPONSE STATUS:", res.status);
                if (!res.ok) throw new Error("Error de Login")
                return res.json();
            })
            .then(data => {
                console.log("TOKEN:", data.token);
                localStorage.setItem("token", data.token);
                navigate("/dashboard");
            })
            .catch(err => {
                console.error(err);
                alert("Credenciales incorrectas");
            });
    };

    return (
        <div>
            <h1>Login</h1>
                <input 
                    type="text"
                    placeholder="username"
                    value={username}
                    onChange={(e) => setUsername(e.target.value)} 
                />
                <input 
                    type="password" 
                    placeholder="password"
                    value={password}
                    onChange={e => setPassword(e.target.value)}
                />
                <button onClick={handleLogin}>Login</button>
        </div>
    );
}

export default Login;