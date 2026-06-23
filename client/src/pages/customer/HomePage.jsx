import { useEffect, useState } from "react";
import { listProducts } from "../../api/products";
import { checkout } from "../../api/orders";
import { useCart } from "../../context/CartContext";
import { useAuth } from "../../context/AuthContext";
import { useNavigate } from "react-router-dom";
import { lak } from "../../utils/formatCurrency";

export default function HomePage() {
  const [products, setProducts] = useState([]);
  const { items, add, remove, total, clear } = useCart();
  const { user } = useAuth();
  const nav = useNavigate();
  const [paying, setPaying] = useState(false);

  useEffect(() => { listProducts().then(setProducts); }, []);

  const pay = async () => {
    if (!user) return nav("/login");
    setPaying(true);
    try {
      const body = items.map(i => ({ productId: i.product.id, quantity: i.quantity }));
      const { redirectURL } = await checkout(body);
      clear();
      window.location.href = redirectURL;
    } catch {
      setPaying(false);
      alert("Could not start payment. Try again.");
    }
  };

  return (
    <div className="max-w-6xl mx-auto px-4 py-8 grid md:grid-cols-3 gap-8">
      <section className="md:col-span-2">
        <h1 className="text-3xl font-bold mb-6">Shop</h1>
        <div className="grid sm:grid-cols-2 gap-5">
          {products.map(p => (
            <div key={p.id} className="bg-white border border-gray-200 rounded-2xl overflow-hidden">
              <img src={p.imageUrl} alt={p.name} className="w-full h-44 object-cover" />
              <div className="p-4">
                <h3 className="font-bold text-lg">{p.name}</h3>
                <p className="text-sm text-gray-500 mb-2">{p.description}</p>
                <div className="flex items-center justify-between">
                  <span className="font-bold text-amber-600">{lak(p.price)}</span>
                  <button onClick={() => add(p)}
                    className="px-3 py-1.5 bg-teal-700 text-white rounded-lg text-sm cursor-pointer">Add</button>
                </div>
              </div>
            </div>
          ))}
        </div>
      </section>

      <aside className="bg-white border border-gray-200 rounded-2xl p-5 h-fit sticky top-6">
        <h2 className="text-xl font-bold mb-4">Cart</h2>
        {items.length === 0 && <p className="text-sm text-gray-400">Your cart is empty.</p>}
        {items.map(i => (
          <div key={i.product.id} className="flex justify-between items-center mb-2 text-sm">
            <span>{i.product.name} &times; {i.quantity}</span>
            <button onClick={() => remove(i.product.id)} className="text-red-500 cursor-pointer">remove</button>
          </div>
        ))}
        {items.length > 0 && (
          <>
            <div className="flex justify-between font-bold mt-4 pt-4 border-t border-gray-200">
              <span>Total</span><span className="text-amber-600">{lak(total)}</span>
            </div>
            <button disabled={paying} onClick={pay}
              className="w-full mt-4 py-2 bg-gray-900 text-white rounded-lg font-medium disabled:opacity-50 cursor-pointer">
              {paying ? "Redirecting..." : "Pay now"}
            </button>
          </>
        )}
      </aside>
    </div>
  );
}
