
const API_URL = "http://localhost:8080/api/conference-rooms";

const form = document.getElementById("conferenceForm");

// GET ALL ROOMS

async function getRooms() {

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to fetch rooms");
        }

        const rooms = await response.json();

        displayRooms(rooms);
        updateDashboard(rooms);

    } catch (error) {

        alert("Unable to connect to backend. Check Spring Boot.");

        document.getElementById("roomTable").innerHTML =
            `<tr><td colspan="10">Unable to load rooms.</td></tr>`;
    }
}

// DISPLAY ROOMS

function displayRooms(rooms) {

    const table = document.getElementById("roomTable");

    table.innerHTML = "";

    if (rooms.length === 0) {

        table.innerHTML =
            `<tr><td colspan="10">No conference rooms found.</td></tr>`;

        return;
    }

    rooms.forEach(room => {

        const row = document.createElement("tr");

        const status = String(room.roomStatus || "").toLowerCase();

        const statusClass =
            status === "available" ? "available" :
            status === "booked" ? "booked" :
            status === "maintenance" ? "maintenance" : "";

        row.innerHTML = `

            <td>${room.roomId}</td>

            <td>${escapeHTML(room.roomName)}</td>

            <td>${escapeHTML(room.roomNumber)}</td>

            <td>${escapeHTML(room.buildingName)}</td>

            <td>${room.floorNumber}</td>

            <td>${room.seatingCapacity}</td>

            <td>${escapeHTML(room.equipmentAvailable)}</td>

            <td>₹${Number(room.hourlyCharge).toFixed(2)}</td>

            <td>
                <span class="status ${statusClass}">
                    ${escapeHTML(room.roomStatus)}
                </span>
            </td>

            <td>
                <button class="edit-btn"
                    onclick="editRoom(${room.roomId})">
                    Edit
                </button>

                <button class="delete-btn"
                    onclick="deleteRoom(${room.roomId})">
                    Delete
                </button>
            </td>
        `;

        table.appendChild(row);

    });
}

// PREVENT HTML INJECTION

function escapeHTML(value) {

    return String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[char]);
}

// DASHBOARD

function updateDashboard(rooms) {

    document.getElementById("totalRooms").innerText =
        rooms.length;

    const totalCapacity = rooms.reduce(
        (sum, room) => sum + Number(room.seatingCapacity || 0), 0
    );

    const available = rooms.filter(
        room => room.roomStatus?.toLowerCase() === "available"
    ).length;

    const booked = rooms.filter(
        room => room.roomStatus?.toLowerCase() === "booked"
    ).length;

    document.getElementById("totalCapacity").innerText =
        totalCapacity;

    document.getElementById("availableRooms").innerText =
        available;

    document.getElementById("bookedRooms").innerText =
        booked;
}

// POST AND PUT

form.addEventListener("submit", async function(event) {

    event.preventDefault();

    const id = document.getElementById("roomId").value;

    const conferenceRoom = {

        roomName: document.getElementById("roomName").value,

        roomNumber: document.getElementById("roomNumber").value,

        buildingName: document.getElementById("buildingName").value,

        floorNumber: Number(document.getElementById("floorNumber").value),

        seatingCapacity: Number(document.getElementById("seatingCapacity").value),

        equipmentAvailable: document.getElementById("equipmentAvailable").value,

        hourlyCharge: Number(document.getElementById("hourlyCharge").value),

        roomStatus: document.getElementById("roomStatus").value

    };

    try {

        const response = await fetch(
            id ? `${API_URL}/${id}` : API_URL,
            {
                method: id ? "PUT" : "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(conferenceRoom)
            }
        );

        if (!response.ok) {
            throw new Error("Operation failed");
        }

        alert(id ?
            "Conference room updated successfully!" :
            "Conference room added successfully!"
        );

        resetForm();

        getRooms();

    } catch (error) {

        alert("Error saving conference room.");
    }

});

// GET ROOM BY ID FOR EDIT

async function editRoom(id) {

    try {

        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Room not found");
        }

        const room = await response.json();

        document.getElementById("roomId").value = room.roomId;

        document.getElementById("roomName").value = room.roomName;

        document.getElementById("roomNumber").value = room.roomNumber;

        document.getElementById("buildingName").value = room.buildingName;

        document.getElementById("floorNumber").value = room.floorNumber;

        document.getElementById("seatingCapacity").value = room.seatingCapacity;

        document.getElementById("equipmentAvailable").value = room.equipmentAvailable;

        document.getElementById("hourlyCharge").value = room.hourlyCharge;

        document.getElementById("roomStatus").value = room.roomStatus;

        document.getElementById("formTitle").innerText =
            "Update Conference Room";

        document.getElementById("submitBtn").innerText =
            "Update Room";

        document.getElementById("cancelBtn").style.display =
            "inline-block";

        document.getElementById("roomForm").scrollIntoView({
            behavior: "smooth"
        });

    } catch (error) {

        alert("Unable to retrieve conference room.");

    }
}

// DELETE ROOM

async function deleteRoom(id) {

    if (!confirm("Are you sure you want to delete this room?")) {
        return;
    }

    try {

        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Delete failed");
        }

        alert("Conference room deleted successfully!");

        getRooms();

    } catch (error) {

        alert("Unable to delete conference room.");
    }
}

// SEARCH ROOM BY ID

async function searchRoom() {

    const id = document.getElementById("searchId").value;

    if (!id) {

        alert("Please enter Room ID");

        return;
    }

    try {

        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Room not found");
        }

        const room = await response.json();

        displayRooms([room]);

    } catch (error) {

        alert("Conference room not found!");
    }
}

// RESET FORM

function resetForm() {

    form.reset();

    document.getElementById("roomId").value = "";

    document.getElementById("formTitle").innerText =
        "Add Conference Room";

    document.getElementById("submitBtn").innerText =
        "Add Room";

    document.getElementById("cancelBtn").style.display =
        "none";
}

// LOAD ROOMS WHEN PAGE OPENS

document.getElementById("cancelBtn").style.display = "none";

getRooms();
