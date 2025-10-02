// ------------------------------
// Run After DOM is Loaded
// ------------------------------
document.addEventListener("DOMContentLoaded", () => {

  // ------------------------------
  // Welcome Alert
  // ------------------------------
  alert("Welcome to my profile page!");

  // ------------------------------
  // Dark/Light Mode Toggle
  // ------------------------------
  const toggleBtn = document.getElementById("toggleTheme");
  const body = document.body;

  if (toggleBtn) {
    toggleBtn.addEventListener("click", () => {
      body.classList.toggle("dark-theme"); // matches CSS class

      toggleBtn.textContent = body.classList.contains("dark-theme")
        ? "Light Mode"
        : "Dark Mode";
    });
  }

  // ------------------------------
  // Form Validation + Send to Backend
  // ------------------------------
  const form = document.querySelector("form");
  if (form) {
    form.addEventListener("submit", async (event) => {
      event.preventDefault(); // stop default submit

      const name = document.getElementById("name")?.value.trim() || "";
      const email = document.getElementById("email")?.value.trim() || "";
      const message = document.getElementById("message")?.value.trim() || "";

      // Empty fields check
      if (!name || !email || !message) {
        alert("All fields are required!");
        return;
      }

      // Email regex
      const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/;
      if (!emailPattern.test(email)) {
        alert("Please enter a valid email address!");
        return;
      }

      // Prepare data
      const formData = { name, email, message };

      try {
        // Send data to backend
        const response = await fetch("http://localhost:8080/api/contact", {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify(formData),
        });

        if (response.ok) {
          alert("Form submitted successfully!");
          form.reset();
        } else {
          alert("Something went wrong! Please try again.");
        }
      } catch (error) {
        console.error("Error:", error);
        alert("Error sending form. Check backend connection.");
      }
    });
  }
});