import api from "./axios";
export const checkout    = (items) => api.post("/api/orders", { items }).then(r => r.data);
export const getOrder    = (orderNo) => api.get(`/api/orders/${orderNo}`).then(r => r.data);
export const listAllOrders = () => api.get("/api/admin/orders").then(r => r.data);
