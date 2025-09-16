const API_URL = "http://localhost:8080/orders";

function log(msg) {
  document.getElementById("console").textContent += msg + "\n";
}

async function placeOrder() {
  const delivery = document.getElementById("delivery").value;
  const res = await fetch(`${API_URL}/place?type=${delivery}`, { method: "POST" });
  const msg = await res.text();
  log(msg);
}

async function cancelOrder() {
  const res = await fetch(`${API_URL}/cancel`, { method: "POST" });
  const msg = await res.text();
  log(msg);
}

async function trackOrder() {
  const res = await fetch(`${API_URL}/track`);
  const msg = await res.text();
  log(msg);
}