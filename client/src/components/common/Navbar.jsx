import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../../context/AuthContext";

export default function Navbar() {
  const { user, logout } = useAuth();
  const nav = useNavigate();

  const handleLogout = () => { logout(); nav("/login"); };

  return (
    <nav className="bg-white border-b border-gray-200 px-4 py-3 flex items-center justify-between">
      <Link to="/" className="font-bold text-lg text-teal-700">LabShop</Link>
      <div className="flex items-center gap-4 text-sm">
        {user ? (
          <>
            <span>{user.name} ({user.role})</span>
            {user.role === "ADMIN" && <Link to="/admin" className="text-teal-600">Admin</Link>}
            <button onClick={handleLogout} className="text-red-500">Logout</button>
          </>
        ) : (
          <Link to="/login" className="text-teal-600">Login</Link>
        )}
      </div>
    </nav>
  );
}
