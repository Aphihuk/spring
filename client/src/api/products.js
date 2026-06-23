import api from "./axios";
export const listProducts  = () => api.get("/api/products").then(r => r.data);
export const createProduct = (data) => api.post("/api/admin/products", data).then(r => r.data);
