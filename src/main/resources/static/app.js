// ================= LOGIN FUNCTION =================
function login() {

    let email = document.getElementById("email").value;
    let password = document.getElementById("password").value;

    fetch("http://localhost:8087/auth/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: "email=" + email + "&password=" + password
    })
        .then(res => {
            if (!res.ok) {
                throw new Error("Login request failed");
            }
            return res.json();
        })
        .then(data => {

            if (!data) {
                alert("Invalid login");
                return;
            }

            // store logged-in user id
            localStorage.setItem("userId", data.id);

            // redirect to portal page
            window.location.href = "portal.html";

        })
        .catch(error => {
            console.error(error);
            alert("Login error");
        });

}


// ================= REGISTER FUNCTION =================
function registerUser(event) {

    event.preventDefault();

    let fullname = document.getElementById("fullname").value;
    let voterId = document.getElementById("voterId").value;
    let email = document.getElementById("regEmail").value;
    let password = document.getElementById("regPassword").value;

    fetch("http://localhost:8087/auth/register", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            fullname: fullname,
            voterId: voterId,
            email: email,
            password: password
        })
    })
        .then(res => {
            if (!res.ok) {
                return res.text().then(text => { throw new Error(text); });
            }
            return res.text();
        })
        .then(data => {

            let msg = document.getElementById("registerMsg");

            msg.innerText = data;

            if (data === "Registration successful") {
                msg.style.color = "green";

                setTimeout(() => {
                    window.location.href = "index.html";
                }, 1500);

            } else {
                msg.style.color = "red";
            }

        })
        .catch(error => {
            console.error(error);
            alert("Error: " + error.message);
        });

}


// ================= VOTE FUNCTION =================
function vote(candidateId) {

    let userId = localStorage.getItem("userId");

    if (!userId) {
        alert("Please login first");
        window.location.href = "index.html";
        return;
    }

    fetch("http://localhost:8087/vote?userId=" + userId + "&candidateId=" + candidateId, {
        method: "POST"
    })
        .then(response => {
            if (!response.ok) {
                throw new Error("Vote failed");
            }
            return response.text();
        })
        .then(data => {

            // show vote success message
            alert(data);

            // after clicking OK go back to portal page
            window.location.href = "index.html";

        })
        .catch(error => {
            console.error(error);
            alert("Vote error");
        });

}


// ================= LOGOUT FUNCTION =================
function logout() {

    localStorage.removeItem("userId");

    window.location.href = "index.html";

}


// ================= PAGE PROTECTION =================
function checkLogin() {

    if (!localStorage.getItem("userId")) {
        alert("Please login first");
        window.location.href = "index.html";
    }

}


// ================= LOAD CANDIDATES =================
function loadCandidates() {

    fetch("http://localhost:8087/candidates")
        .then(response => response.json())
        .then(candidates => {

            let container = document.getElementById("candidateContainer");
            container.innerHTML = "";

            candidates.forEach(candidate => {

                let div = document.createElement("div");
                div.className = "candidate";

                div.innerHTML = `
<img class="candidateImage" src="/images/${candidate.image}" alt="${candidate.name}">

<div class="candidateInfo">
<h3>${candidate.name}</h3>
<p>${candidate.party}</p>
</div>

<button onclick="vote(${candidate.id})">Vote</button>
`;

                container.appendChild(div);

            });

        })
        .catch(error => {
            console.error(error);
            alert("Failed to load candidates");
        });

}