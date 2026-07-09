const overlay = document.querySelector(".overlay");
const panel = document.querySelector(".detail-panel");

function openPanel() {

    overlay.classList.add("active");
    panel.classList.add("active");

}

function closePanel() {

    overlay.classList.remove("active");
    panel.classList.remove("active");

}

overlay.addEventListener("click", closePanel);

document
        .querySelector(".close-panel")
        .addEventListener("click", closePanel);

document.querySelectorAll(".cigar-card").forEach(card => {

    console.log("tarjeta pulsada");
    card.addEventListener("click", openPanel);

});