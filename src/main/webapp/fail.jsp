<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Transaction Failed</title>

<style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: 'Poppins', sans-serif;
    }

    body {
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        background: linear-gradient(135deg, #2b0000, #5c0000, #ff1a1a);
        overflow: hidden;
    }

    /* Animated background glow */
    body::before {
        content: "";
        position: absolute;
        width: 350px;
        height: 350px;
        background: radial-gradient(circle, #ff000055, #ff444433, transparent);
        filter: blur(60px);
        animation: glow 6s ease-in-out infinite alternate;
    }

    @keyframes glow {
        0% { transform: translate(-120px, -80px); }
        100% { transform: translate(120px, 80px); }
    }

    /* Failure Card */
    .card {
        background: rgba(255, 0, 0, 0.15);
        padding: 40px 50px;
        border-radius: 20px;
        color: #fff;
        text-align: center;
        position: relative;
        backdrop-filter: blur(10px);
        box-shadow: 0 0 20px rgba(255,0,0,0.4);
        animation: shake 0.4s ease-in-out, fadeIn 0.8s ease-in-out;
    }

    /* Red neon border */
    .card::before {
        content: "";
        position: absolute;
        inset: 0;
        border-radius: 20px;
        padding: 3px;
        background: linear-gradient(135deg, #ff0000, #ff4d4d, #ff3333);
        -webkit-mask: 
            linear-gradient(#000 0 0) content-box,
            linear-gradient(#000 0 0);
        -webkit-mask-composite: xor;
                mask-composite: exclude;
        animation: borderGlow 3s linear infinite;
    }

    @keyframes borderGlow {
        0% { filter: hue-rotate(0deg); }
        100% { filter: hue-rotate(360deg); }
    }

    /* Shake animation (error effect) */
    @keyframes shake {
        0% { transform: translateX(0); }
        25% { transform: translateX(-8px); }
        50% { transform: translateX(8px); }
        75% { transform: translateX(-8px); }
        100% { transform: translateX(0); }
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: scale(0.95); }
        to   { opacity: 1; transform: scale(1); }
    }

    h1 {
        font-size: 34px;
        margin-bottom: 15px;
        text-shadow: 0 0 10px #ff3b3b;
    }

    p {
        font-size: 18px;
        color: #ffdcdc;
    }

    /* Back button */
    a {
        display: inline-block;
        margin-top: 25px;
        padding: 12px 25px;
        background: #fff;
        color: #700000;
        font-weight: 600;
        text-decoration: none;
        border-radius: 10px;
        font-size: 16px;
        transition: 0.3s ease;
        box-shadow: 0 4px 12px rgba(255,0,0,0.3);
    }

    a:hover {
        background: #ffe5e5;
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(255,0,0,0.4);
    }

</style>
</head>

<body>

<div class="card">
    <h1>❌ Transaction Failed</h1>

    <p>
        <%
            String errorMsg = (String) request.getAttribute("msg");
            if (errorMsg != null) {
                out.print(errorMsg);
            } else {
                out.print("Either insufficient balance or account not found.");
            }
        %>
    </p>

    <a href="transfer.html">Back to Transfer Page</a>
</div>

</body>
</html>
