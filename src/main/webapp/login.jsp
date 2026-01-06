<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>

<style>
    body {
        background: linear-gradient(135deg, #1e3c72, #2a5298);
        font-family: 'Poppins', sans-serif;
        color: #fff;
        margin: 0;
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        text-align: center;
    }

    .box {
        background: rgba(255, 255, 255, 0.1);
        padding: 40px 50px;
        border-radius: 20px;
        backdrop-filter: blur(10px);
        box-shadow: 0 8px 25px rgba(0,0,0,0.4);
        animation: fadeIn 0.7s ease-out;
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: scale(0.8); }
        to { opacity: 1; transform: scale(1); }
    }

    h1 {
        font-size: 28px;
        margin-bottom: 20px;
        color: #00eaff;
        text-shadow: 0 0 10px #00eaff;
    }

    a {
        text-decoration: none;
        color: #fff;
        background: linear-gradient(90deg, #00c6ff, #0072ff);
        padding: 12px 25px;
        border-radius: 10px;
        font-weight: bold;
        transition: 0.3s ease;
        display: inline-block;
        margin: 12px 0;
        font-size: 16px;
    }

    a:hover {
        background: linear-gradient(90deg, #0072ff, #00c6ff);
        transform: scale(1.06);
        box-shadow: 0 0 15px #00eaff;
    }
</style>

</head>
<body>

<div class="box">

    <h1>
        <%
            String data = (String) request.getAttribute("msg");
            if(data != null){
                out.println(data);
            }
        %>
    </h1>

    <a href="deposite.html">Deposit Money</a><br>
    <a href="transion.html">Transfer Money</a><br>

</div>

</body>
</html>
