import { Link } from "react-router-dom";

export default function PaymentCancel() {
  return (
    <div className="max-w-md mx-auto mt-20 text-center p-8 bg-white border border-gray-200 rounded-2xl">
      <h1 className="text-2xl font-bold mb-2">Payment cancelled</h1>
      <p className="text-gray-500 mb-6">Your payment was not completed.</p>
      <Link to="/" className="px-4 py-2 bg-teal-700 text-white rounded-lg">Back to shop</Link>
    </div>
  );
}
