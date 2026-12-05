const API_URL = "http://localhost:2013/api/catering-packages";

const form = document.getElementById("packageForm");
const packageTable = document.getElementById("packageTable");
const message = document.getElementById("message");

const saveBtn = document.getElementById("saveBtn");
const formTitle = document.getElementById("formTitle");

let editingId = null;

// Load all packages
async function loadPackages() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch packages");
        }

        const packages = await response.json();

        packageTable.innerHTML = "";

        if (packages.length === 0) {
            packageTable.innerHTML =
                `<tr><td colspan="8">No packages available</td></tr>`;
            return;
        }

        packages.forEach(item => {
            const row = document.createElement("tr");

            const values = [
                item.packageid,
                item.packagename,
                item.foodcategory,
                item.mealtype,
                "₹" + item.priceperperson,
                `${item.minimumguests} - ${item.maximumguests}`,
                item.packagedescription
            ];

            values.forEach(value => {
                const cell = document.createElement("td");
                cell.textContent = value ?? "";
                row.appendChild(cell);
            });

            const actionCell = document.createElement("td");

            const editButton = document.createElement("button");
            editButton.textContent = "Edit";
            editButton.className = "edit-btn";
            editButton.addEventListener("click", () => editPackage(item));

            const deleteButton = document.createElement("button");
            deleteButton.textContent = "Delete";
            deleteButton.className = "delete-btn";
            deleteButton.addEventListener("click", () =>
                deletePackage(item.packageid)
            );

            actionCell.appendChild(editButton);
            actionCell.appendChild(deleteButton);

            row.appendChild(actionCell);
            packageTable.appendChild(row);
        });

    } catch (error) {
        packageTable.innerHTML =
            `<tr><td colspan="8">Failed to load packages. Check the backend.</td></tr>`;

        showMessage(error.message, "error");
    }
}

// Add or Update package
form.addEventListener("submit", async function(event) {
    event.preventDefault();

    const packageData = {
        packagename: document.getElementById("packagename").value.trim(),
        foodcategory: document.getElementById("foodcategory").value,
        mealtype: document.getElementById("mealtype").value,
        priceperperson: Number(document.getElementById("priceperperson").value),
        minimumguests: Number(document.getElementById("minimumguests").value),
        maximumguests: Number(document.getElementById("maximumguests").value),
        packagedescription: document.getElementById("packagedescription").value.trim()
    };

    if (packageData.minimumguests > packageData.maximumguests) {
        showMessage("Minimum guests cannot exceed maximum guests.", "error");
        return;
    }

    const url = editingId
        ? `${API_URL}/${editingId}`
        : API_URL;

    const method = editingId ? "PUT" : "POST";

    try {
        const response = await fetch(url, {
            method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(packageData)
        });

        if (!response.ok) {
            throw new Error("Unable to save package");
        }

        showMessage(
            editingId
                ? "Package updated successfully!"
                : "Package added successfully!",
            "success"
        );

        clearForm();
        loadPackages();

    } catch (error) {
        showMessage(error.message, "error");
    }
});

// Edit package
function editPackage(item) {
    editingId = item.packageid;

    document.getElementById("packagename").value = item.packagename;
    document.getElementById("foodcategory").value = item.foodcategory;
    document.getElementById("mealtype").value = item.mealtype;
    document.getElementById("priceperperson").value = item.priceperperson;
    document.getElementById("minimumguests").value = item.minimumguests;
    document.getElementById("maximumguests").value = item.maximumguests;
    document.getElementById("packagedescription").value =
        item.packagedescription;

    formTitle.textContent = "Update Catering Package";
    saveBtn.textContent = "Update Package";

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}

// Delete package
async function deletePackage(id) {
    if (!confirm("Are you sure you want to delete this package?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete package");
        }

        showMessage("Package deleted successfully!", "success");
        loadPackages();

    } catch (error) {
        showMessage(error.message, "error");
    }
}

// Clear form
function clearForm() {
    form.reset();
    editingId = null;

    formTitle.textContent = "Add New Package";
    saveBtn.textContent = "Add Package";
}

// Display messages
function showMessage(text, type) {
    message.textContent = text;
    message.className = type;

    setTimeout(() => {
        message.textContent = "";
        message.className = "";
    }, 3000);
}

// Button events
document.getElementById("clearBtn").addEventListener("click", clearForm);

document.getElementById("refreshBtn").addEventListener("click", loadPackages);

// Load packages when page opens
loadPackages();