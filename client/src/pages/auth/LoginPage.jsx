import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { useAuth } from "../../context/AuthContext";

export default function LoginPage() {
  const { login } = useAuth();
  const nav = useNavigate();
  const [form, setForm] = useState({ email: "", password: "" });
  const [error, setError] = useState("");

  const submit = async () => {
    try {
      const u = await login(form);
      nav(u?.role === "ADMIN" ? "/admin" : "/");
    } catch { setError("Email or password is incorrect."); }
  };

  return (
    <div className="max-w-sm mx-auto mt-16 p-6 bg-white rounded-2xl border border-gray-200">
      <h1 className="text-2xl font-bold mb-4">Log in</h1>
      {error && <p className="text-red-600 text-sm mb-3">{error}</p>}
      <input className="w-full mb-3 px-3 py-2 border border-gray-200 rounded-lg"
        placeholder="Email" value={form.email}
        onChange={e => setForm({ ...form, email: e.target.value })} />
      <input type="password" className="w-full mb-4 px-3 py-2 border border-gray-200 rounded-lg"
        placeholder="Password" value={form.password}
        onChange={e => setForm({ ...form, password: e.target.value })} />
      <button onClick={submit}
        className="w-full py-2 bg-teal-700 text-white rounded-lg font-medium cursor-pointer">Log in</button>
      <p className="text-sm mt-4 text-center">
        No account? <Link to="/register" className="text-teal-600">Register</Link>
      </p>
    </div>
  );
}
