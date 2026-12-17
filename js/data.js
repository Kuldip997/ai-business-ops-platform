// js/data.js
async function loadRequests() {
  const response = await fetch("data/requests.json");

  if (!response.ok) {
    throw new Error(`Could not load requests (${response.status})`);
  }

  return response.json();
}