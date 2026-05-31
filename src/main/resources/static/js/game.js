document.addEventListener('DOMContentLoaded', () => {
    
    const submitBtn = document.getElementById('submitPuzzleBtn');
    if (submitBtn) {
        submitBtn.addEventListener('click', submitPuzzle);
    }

});

function submitPuzzle() {
    const puzzleId = document.getElementById('puzzleId').value;
    const answer = document.getElementById('puzzleAnswer').value;
    
    if(!answer) {
        showToast("Please enter an answer!");
        return;
    }

    const payload = {
        puzzleId: parseInt(puzzleId),
        answer: answer
    };

    fetch('/api/puzzle/submit', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(payload)
    })
    .then(response => response.json())
    .then(data => {
        handlePuzzleResult(data);
    })
    .catch(error => {
        console.error('Error:', error);
        showToast("Error submitting puzzle.");
    });
}

function handlePuzzleResult(data) {
    const resultDiv = document.getElementById('resultDiv');
    resultDiv.style.display = 'block';
    
    let html = `<h3 class="rpg-title">${data.message}</h3>`;
    html += `<p>XP Earned: ${data.xpEarned}</p>`;
    html += `<p>Total XP: ${data.totalXp}</p>`;
    
    if(data.quote) {
        html += `<div class="wisdom-scroll-container mt-4 text-center"><p>${data.quote}</p></div>`;
    }

    if(data.achievementsUnlocked && data.achievementsUnlocked.length > 0) {
        html += `<div class="mt-3"><h4 class="rpg-title">Achievements Unlocked!</h4>`;
        data.achievementsUnlocked.forEach(a => {
            html += `<div class="badge bg-warning text-dark me-2 p-2" style="font-size: 1rem;"><i class="bi bi-trophy"></i> ${a}</div>`;
        });
        html += `</div>`;
    }

    resultDiv.innerHTML = html;
    resultDiv.className = data.correct ? 'rpg-container success-glow mt-4' : 'rpg-container mt-4';
    
    if(data.correct) {
        setTimeout(() => {
            window.location.href = '/map';
        }, 5000);
    }
}

function showToast(message) {
    alert(message); // Could be upgraded to a fancy custom modal
}
