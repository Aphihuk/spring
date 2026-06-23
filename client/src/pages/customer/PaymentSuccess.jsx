import { useEffect, useState } from "react";
import { useSearchParams, Link } from "react-router-dom";
import { getOrder } from "../../api/orders";

export default function PaymentSuccess() {
  const [params] = useSearchParams();
  const orderNo = params.get("orderNo");
  const [status, setStatus] = useState("checking");

  useEffect(() => {
    if (!orderNo) return;
    let tries = 0;
    const id = setInterval(async () => {
      tries++;
      try {
        const order = await getOrder(orderNo);
        if (order.status === "PAID") { setStatus("paid"); clearInterval(id); }
      } catch {}
      if (tries > 15) { setStatus("pending"); clearInterval(id); }
    }, 2000);
    return () => clearInterval(id);
  }, [orderNo]);

  return (
    <div className="max-w-md mx-auto mt-20 text-center p-8 bg-white border border-gray-200 rounded-2xl">
      {status === "checking" && <p>Confirming your payment...</p>}
      {status === "paid" && (
        <>
          <h1 className="text-2xl font-bold text-teal-700 mb-2">Payment confirmed</h1>
          <p className="text-gray-500 mb-6">Order {orderNo} is paid. Thank you.</p>
        </>
      )}
      {status === "pending" && (
        <>
          <h1 className="text-2xl font-bold mb-2">Still processing</h1>
          <p className="text-gray-500 mb-6">We haven't received confirmation yet. It may take a moment.</p>
        </>
      )}
      <Link to="/" className="px-4 py-2 bg-teal-700 text-white rounded-lg">Back to shop</Link>
    </div>
  );
}
