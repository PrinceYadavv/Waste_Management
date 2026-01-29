const BASE_URL = "http://localhost:8080";

/* ================= REGISTER ================= */
function register() {
  fetch(BASE_URL + "/auth/register", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      name: document.getElementById("reg-name").value,
      email: document.getElementById("reg-email").value,
      password: document.getElementById("reg-password").value,
      area: document.getElementById("reg-area").value,
      role: document.getElementById("reg-role").value
    })
  })
  .then(res => {
    if (!res.ok) throw new Error("Register failed");
    alert("Registered successfully");
  });
}
function login() {
  const email = document.getElementById("r-email").value;
  const password = document.getElementById("r-password").value;

  fetch("http://localhost:8080/auth/login", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ email, password })
  })
  .then(res => {
    if (!res.ok) throw new Error("Invalid credentials");
    return res.json();
  })
  .then(data => {
    if (data.role ==="ROLE_USER") {
      window.location.href = "user.html";
    } else if (data.role === "ROLE_ADMIN") {
      window.location.href = "admin.html";
    } else {
      alert("Unknown role");
    }
  })
  .catch(() => alert("Wrong email or password"));
}
/* ================= CREATE PICKUP ================= */
function createPickup() {
  const auth = localStorage.getItem("auth");

  fetch(BASE_URL + "/user/pickups", {
    method: "POST",
    headers: {
      "Authorization": auth,
      "Content-Type": "application/json"
    },
    body: JSON.stringify({
      wasteType: document.getElementById("wasteType").value,
      pickupDate: document.getElementById("pickupDate").value,
      timeSlot: document.getElementById("timeSlot").value
    })
  })
  .then(res => res.json())
  .then(data => {
    console.log(data);
    alert("Pickup created");
  });
}

/* ================= USER PICKUPS ================= */
function loadMyPickups() {
  const auth = localStorage.getItem("auth");

  fetch(BASE_URL + "/user/pickups/my", {
    headers: {
      "Authorization": auth
    }
  })
  .then(res => res.json())
  .then(data => {
    console.log(data);
  });
}

/* ================= ADMIN ================= */
function loadPending() {
  const auth = localStorage.getItem("auth");

  fetch(BASE_URL + "/admin/pickups/pending", {
    headers: {
      "Authorization": auth
    }
  })
  .then(res => res.json())
  .then(data => {
    document.getElementById("pendingList").textContent =
      JSON.stringify(data, null, 2);
  });
}

function assignVehicle(pickupId, vehicleId) {
  const auth = localStorage.getItem("auth");

  fetch(`${BASE_URL}/admin/pickups/${pickupId}/assign/${vehicleId}`, {
    method: "POST",
    headers: { "Authorization": auth }
  })
  .then(() => alert("Vehicle assigned"));
}

function completePickup(pickupId) {
  const auth = localStorage.getItem("auth");

  fetch(`${BASE_URL}/admin/pickups/${pickupId}/complete`, {
    method: "POST",
    headers: { "Authorization": auth }
  })
  .then(() => alert("Pickup completed"));
}