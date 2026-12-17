// js/app.js
let nextId = 102;

const form = document.querySelector("#request-form");
const message = document.querySelector("#form-message");

form.addEventListener("submit", (event) => {
  event.preventDefault();

  if (!form.checkValidity()) {
    form.reportValidity();
    return;
  }

  const data = new FormData(form);
  message.textContent =
    `Demo request received: ${data.get("title")}`;

  // Stretch: add a row to the table
  const tbody = document.querySelector("#request-rows");
  const row = document.createElement("tr");

  [ "REQ-" + nextId++, data.get("title"),
    data.get("category"), data.get("priority"), "Open"
  ].forEach((text) => {
    const td = document.createElement("td");
    td.textContent = text;   // textContent is safe
    row.appendChild(td);
  });
  tbody.appendChild(row);

  form.reset();
});