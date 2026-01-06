<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Message</title>

<style>
    body {
        margin: 0;
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        background: linear-gradient(135deg, #0d1b2a, #1b263b, #415a77);
        font-family: 'Poppins', sans-serif;
    }

    .msg-box {
        background: rgba(255, 255, 255, 0.15);
        backdrop-filter: blur(10px);
        padding: 40px 50px;
        border-radius: 18px;
        box-shadow: 0 0 20px rgba(0,255,255,0.3);
        text-align: center;
        animation: fadeIn 0.7s ease-in-out;
    }

    h1 {
        color: #ffffff;
        margin-bottom: 10px;
        font-size: 30px;
        text-shadow: 0 2px 8px rgba(0,0,0,0.5);
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(20px); }
        to   { opacity: 1; transform: translateY(0); }
    }
</style>

</head>
<body>

<div class="msg-box">
    <h1>
        <%
            String data = (String) request.getAttribute("msg1");

            if (data != null) {
                out.print(data);
            } else {
                out.print("No message received!");
            }
        %>
    </h1>
</div>

</body>
</html>
