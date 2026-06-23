import { useEffect, useState } from "react";
import { createProduct } from "../../api/products";
import { listAllOrders } from "../../api/orders";
import { lak } from "../../utils/formatCurrency";

const empty = { name: "", description: "", price: "", imageUrl: "", stock: "" };

export default function AdminDashboard() {
  const [form, setForm] = useState(empty);
  const [orders, setOrders] = useState([]);
  const [msg, setMsg] = useState("");

  const loadOrders = () => listAllOrders().then(setOrders).catch(() => {});
  useEffect(() => { loadOrders(); }, []);

  const save = async () => {
    try {
      await createProduct({ ...form, price: Number(form.price), stock: Number(form.stock) });
      setForm(empty); setMsg("Product added.");
    } catch { setMsg("Could not add product."); }
  };

  return (
    <div className="max-w-5xl mx-auto px-4 py-8 grid md:grid-cols-2 gap-8">
      <section className="bg-white border border-gray-200 rounded-2xl p-5">
        <h2 className="text-xl font-bold mb-4">Add product</h2>
        {msg && <p className="text-sm text-teal-700 mb-3">{msg}</p>}
        {["name","description","price","imageUrl","stock"].map(k => (
          <input key={k} placeholder={k} value={form[k]}
            onChange={e => setForm({ ...form, [k]: e.target.value })}
            className="w-full mb-3 px-3 py-2 border border-gray-200 rounded-lg" />
        ))}
        <button onClick={save} className="w-full py-2 bg-teal-700 text-white rounded-lg cursor-pointer">Add product</button>
      </section>

      <section className="bg-white border border-gray-200 rounded-2xl p-5">
        <h2 className="text-xl font-bold mb-4">Orders</h2>
        <table className="w-full text-sm">
          <thead><tr className="text-left text-gray-400">
            <th className="py-1">Order</th><th>Total</th><th>Status</th></tr></thead>
          <tbody>
            {orders.map(o => (
              <tr key={o.id} className="border-t border-gray-200">
                <td className="py-2">{o.orderNo}</td>
                <td>{lak(o.totalAmount)}</td>
                <td>
                  <span className={o.status === "PAID" ? "text-teal-700" : "text-gray-400"}>
                    {o.status}
                  </span>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </section>
    </div>
  );
}
