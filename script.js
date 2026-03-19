function check() {
    let text = document.getElementById("news").value.toLowerCase();
    let resultText = document.getElementById("result");

    if (text.includes("fake") || text.includes("rumor") || text.includes("viral")) {
        resultText.innerText = "❌ Likely Fake News";
        resultText.style.color = "red";
    } else {
        resultText.innerText = "✅ Likely Real News";
        resultText.style.color = "green";
    }
}