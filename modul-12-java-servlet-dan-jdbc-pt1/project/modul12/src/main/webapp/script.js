/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


var daftarPraktikan = ["Budi", "Andi"];

function tampilkanRingkasan() {
    var nama = document.getElementById("nama").value;
    var jenjang = document.getElementById("jp").value;

    if (nama === "") {
        document.getElementById("output-js").innerHTML = "Nama masih kosong!";
        return;
    }

    daftarPraktikan.push(nama);

    var peserta = {
        namaLengkap: nama,
        pendidikan: jenjang,
        totalPeserta: daftarPraktikan.length
    };

    document.getElementById("output-js").innerHTML =
        "Data JS: " + peserta.namaLengkap + " (" + peserta.pendidikan + ") | Total antrean: " + peserta.totalPeserta;
}