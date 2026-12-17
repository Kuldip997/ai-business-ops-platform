// js/app.js
let requests = [];

const form = document.querySelector("#request-form");
const message = document.querySelector("#form-message");
const tbody = document.querySelector("#request-rows");
const submitButton = form.querySelector("button[type='submit']");

function createRow(request) {
  const row = document.createElement("tr");

  [ "REQ-" + request.id, request.title,
    request.category, request.priority, request.status
  ].forEach((text) => {
    const td = document.createElement("td");
    td.textContent = text;
    row.appendChild(td);
  });

  return row;
}

function renderRequests() {
  tbody.replaceChildren(...requests.map(createRow));
}

function showTableMessage(text) {
  const row = document.createElement("tr");
  const td = document.createElement("td");
  td.colSpan = 5;
  td.textContent = text;
  row.appendChild(td);
  tbody.replaceChildren(row);
}

async function init() {
  submitButton.disabled = true;
  showTableMessage("Loading requests...");

  try {
    requests = await loadRequests();
    renderRequests();
    submitButton.disabled = false;
  } catch (error) {
    console.error(error);
    showTableMessage("Could not load requests. Please refresh the page.");
  }
}

form.addEventListener("submit", (event) => {
  event.preventDefault();

  if (!form.checkValidity()) {
    form.reportValidity();
    return;
  }

  const data = new FormData(form);
  const newRequest = {
    id: Math.max(100, ...requests.map((r) => r.id)) + 1,
    title: data.get("title"),
    category: data.get("category"),
    priority: data.get("priority"),
    status: "Open",
    requester: "Unassigned"
  };

  requests.push(newRequest);
  renderRequests();
  message.textContent = `Demo request received: ${newRequest.title}`;
  form.reset();
});

init();