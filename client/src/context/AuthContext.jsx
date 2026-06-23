import { createContext, useContext, useState } from "react";
import * as authApi from "../api/auth";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => {
    const raw = localStorage.getItem("user");
    return raw ? JSON.parse(raw) : null;
  });

  const persist = (res) => {
    localStorage.setItem("token", res.token);
    const u = { id: res.userId, name: res.name, email: res.email, role: res.role };
    localStorage.setItem("user", JSON.stringify(u));
    setUser(u);
  };

  const loginUser = async (data) => persist(await authApi.login(data));
  const registerUser = async (data) => persist(await authApi.register(data));
  const logout = () => { localStorage.clear(); setUser(null); };

  return (
    <AuthContext.Provider value={{ user, login: loginUser, register: registerUser, logout }}>
      {children}
    </AuthContext.Provider>
  );
}
export const useAuth = () => useContext(AuthContext);
