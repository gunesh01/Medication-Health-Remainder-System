// ==========================
// Welcome Message
// ==========================

window.onload = function () {
    alert("Welcome to MEDI - Health Reminder System");
};

// ==========================
// Home Page - Get Started
// ==========================

const getStartedBtn = document.getElementById("getStarted");

if (getStartedBtn) {

    getStartedBtn.addEventListener("click", function () {

        window.location.href = "login.html";

    });

}

// ==========================
// Login Page
// ==========================

const loginForm = document.getElementById("loginForm");

if (loginForm) {

    loginForm.addEventListener("submit", function (event) {

        event.preventDefault();

        const email = document.getElementById("email").value;
        const password = document.getElementById("password").value;

        // Temporary Login

        if (email === "doctor@medi.com" && password === "1234") {

            window.location.href = "dashboard.html";

        } else {

            alert("Invalid Email or Password");

        }

    });

}

// ==========================
// Contact Form
// ==========================

const contactForm = document.getElementById("contactForm");

if (contactForm) {

    contactForm.addEventListener("submit", function (event) {

        const name = document.getElementById("name").value;
        const email = document.getElementById("contactEmail").value;

        if (name === "" || email === "") {

            alert("Please fill all required fields.");

            event.preventDefault();

        }

    });

}
// ==========================
// Add Patient Form
// ==========================

const patientForm = document.getElementById("patientForm");

if (patientForm) {

    patientForm.addEventListener("submit", function(event){

        event.preventDefault();

        alert("Patient added successfully!");

        patientForm.reset();

    });

}
// ==========================
// Add Medicine
// ==========================

const medicineForm = document.getElementById("medicineForm");

if (medicineForm) {

    medicineForm.addEventListener("submit", function(event){

        event.preventDefault();

        alert("Medicine added successfully!");

        medicineForm.reset();

    });

}

// ==========================
// Reminder Page
// ==========================

const reminderTable = document.getElementById("reminder");

if(reminderTable){

    console.log("Reminder page loaded successfully.");

}