import { createContext, useContext, useState } from "react";
const CartContext = createContext(null);

export function CartProvider({ children }) {
  const [items, setItems] = useState([]);

  const add = (product) => setItems(prev => {
    const found = prev.find(i => i.product.id === product.id);
    return found
      ? prev.map(i => i.product.id === product.id ? { ...i, quantity: i.quantity + 1 } : i)
      : [...prev, { product, quantity: 1 }];
  });
  const remove = (id) => setItems(prev => prev.filter(i => i.product.id !== id));
  const clear  = () => setItems([]);
  const total  = items.reduce((s, i) => s + i.product.price * i.quantity, 0);

  return (
    <CartContext.Provider value={{ items, add, remove, clear, total }}>
      {children}
    </CartContext.Provider>
  );
}
export const useCart = () => useContext(CartContext);
