document.getElementById("adminLoginForm").addEventListener("submit", function (e) {

    e.preventDefault();

    let username = document.getElementById("adminId").value;
    let password = document.getElementById("adminPassword").value;

    fetch("http://localhost:8087/admin/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: "username=" + username + "&password=" + password
    })
        .then(res => {
            if (!res.ok) {
                throw new Error("Login failed");
            }
            return res.json();
        })
        .then(data => {

            if (!data) {
                document.getElementById("errorMsg").innerText = "Invalid Admin Credentials";
                return;
            }

            localStorage.setItem("adminLoggedIn", "true");

            window.location.href = "adminHome.html";

        })
        .catch(err => {
            document.getElementById("errorMsg").innerText = "Login error";
            console.error(err);
        });

});