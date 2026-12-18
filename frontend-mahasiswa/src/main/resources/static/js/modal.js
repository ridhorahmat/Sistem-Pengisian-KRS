// Membuka modal hapus, datanya diambil dari atribut data-* di tombol
function bukaModal(button) {
    document.getElementById("hapusId").value =
        button.getAttribute("data-id");

    document.getElementById("modalInfo").textContent =
        button.getAttribute("data-info");

    document.getElementById("modalHapus").style.display = "flex";
}

function tutupModal() {
    document.getElementById("modalHapus").style.display = "none";
}

// Klik di luar kotak modal juga menutup modal
document.getElementById("modalHapus").addEventListener("click", function (event) {
    if (event.target === this) {
        tutupModal();
    }
});
