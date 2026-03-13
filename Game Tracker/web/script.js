let games = [];

async function tambahGame() {

    const namaInput = document.getElementById("nama");
    const genreInput = document.getElementById("genre");
    const progressInput = document.getElementById("progress");

    if (namaInput.value === "" || genreInput.value === "" || progressInput.value === "") {

        Swal.fire({
            icon: 'warning',
            title: 'Data Belum Lengkap',
            text: 'Tolong isi semua bidang yang tersedia ya!',
            background: '#1e1b4b',
            color: '#fff'
        });

        return;
    }

    let game = {
        id: Date.now(),
        nama: namaInput.value,
        genre: genreInput.value,
        progress: progressInput.value
    };

    // kirim ke backend Java
    try {

        let data = game.nama + "," + game.genre + "," + game.progress;

        await fetch("http://localhost:8080/addGame", {
            method: "POST",
            body: data
        });

    } catch (error) {

        console.error("Gagal kirim ke server", error);

    }

    games.push(game);

    const Toast = Swal.mixin({
        toast: true,
        position: 'top-end',
        showConfirmButton: false,
        timer: 2000,
        timerProgressBar: true,
        background: '#1e1b4b',
        color: '#fff'
    });

    Toast.fire({
        icon: 'success',
        title: 'Game Berhasil Ditambahkan'
    });

    namaInput.value = "";
    genreInput.value = "";
    progressInput.value = "";

    render();
}

function hapusGame(id) {

    Swal.fire({
        title: 'Hapus Game?',
        text: "Data game ini akan dihapus permanen!",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#ef4444',
        cancelButtonColor: '#64748b',
        confirmButtonText: 'Ya, Hapus!',
        background: '#1e1b4b',
        color: '#fff'
    }).then((result) => {

        if (result.isConfirmed) {

            games = games.filter(g => g.id !== id);

            render();

            Swal.fire({
                title: 'Terhapus!',
                text: 'Game telah dihapus dari library.',
                icon: 'success',
                background: '#1e1b4b',
                color: '#fff',
                timer: 1500,
                showConfirmButton: false
            });

        }

    });

}

function render() {

    const list = document.getElementById("gameList");
    const countText = document.getElementById("gameCount");

    list.innerHTML = "";

    if (countText) {
        countText.innerText = `${games.length} Games`;
    }

    games.forEach(g => {

        let card = document.createElement("div");

        card.className = "card";

        card.innerHTML = `
            <h3>${g.nama}</h3>
            <span class="genre">${g.genre}</span>

            <div class="progress-bar">
                <div class="progress" style="width:${g.progress}%"></div>
            </div>

            <div class="card-footer">
                <span>${g.progress}% Complete</span>
                <button class="btn-delete" onclick="hapusGame(${g.id})">Hapus</button>
            </div>
        `;

        list.appendChild(card);

    });

}