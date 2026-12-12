<%-- 
    Document   : hasil
    Created on : 11 Dec 2026, 23.55.42
    Author     : ACER
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hasil Input JSP</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="container">
        <h1>Data Berhasil Diterima Server (JSP)</h1>
        <p><strong>Waktu Server:</strong> <%= new java.util.Date() %></p>
        <p><strong>Nama:</strong> <%= request.getParameter("nama_input") %></p>
        <p><strong>Email:</strong> <%= request.getParameter("email_input") %></p>
        <p><strong>Jenis Kelamin:</strong> <%= request.getParameter("jk_input") %></p>
        <p><strong>Jenjang Pendidikan:</strong> <%= request.getParameter("jp_input") %></p>
        <p><strong>Kritik & Saran:</strong> <%= request.getParameter("kritik_saran") %></p>
        <br>
        <a href="index.html">Kembali ke Halaman Utama</a>
    </div>
</body>
</html>