// ================= LOGOUT =================
function logout() {
    localStorage.removeItem("adminLoggedIn");
    window.location.href = "adminLogin.html";
}


// ================= LOAD DASHBOARD =================
window.onload = function () {
    loadResults();
    loadTotalVoters();
};


// ================= LOAD CANDIDATE RESULTS =================
function loadResults() {

    fetch("http://localhost:8087/admin/results")
        .then(res => res.json())
        .then(data => {

            let table = document.getElementById("candidateTable");
            table.innerHTML = "";

            let maxVotes = 0;
            let totalVotes = 0;
            let winners = [];

            data.forEach(candidate => {

                let row = document.createElement("tr");

                row.innerHTML = `
                <td>${candidate.name}</td>
                <td>${candidate.party}</td>
                <td>${candidate.voteCount}</td>
                `;

                table.appendChild(row);

                totalVotes += candidate.voteCount;

                // winner logic
                if (candidate.voteCount > maxVotes) {
                    maxVotes = candidate.voteCount;
                    winners = [candidate.name];
                }
                else if (candidate.voteCount === maxVotes && maxVotes > 0) {
                    winners.push(candidate.name);
                }

            });

            document.getElementById("totalVotes").innerText = totalVotes;

            // display winner or tie
            if (winners.length === 1) {

                document.getElementById("winnerName").innerText = winners[0];
                document.getElementById("winnerMessage").innerText = "";

            }
            else if (winners.length > 1) {

                document.getElementById("winnerName").innerText = "Tie";
                document.getElementById("winnerMessage").innerText =
                    winners.join(", ");

            }
            else {

                document.getElementById("winnerName").innerText = "No Votes Yet";
                document.getElementById("winnerMessage").innerText = "";

            }

        })
        .catch(error => {
            console.log(error);
            alert("Error loading results");
        });

}


// ================= LOAD TOTAL VOTERS =================
function loadTotalVoters() {

    fetch("http://localhost:8087/admin/total-voters")
        .then(res => res.text())
        .then(data => {
            document.getElementById("totalVoters").innerText = data;
        })
        .catch(error => {
            console.log(error);
            alert("Error loading voters");
        });

}