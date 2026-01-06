<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Deposit Message</title>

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
        color: #fff;
        min-width: 350px;
    }

    h1 {
        font-size: 30px;
        text-shadow: 0 2px 8px rgba(0,0,0,0.6);
    }

    p {
        font-size: 20px;
        margin: 15px 0;
        font-weight: 600;
        color: #00ffcc;
        text-shadow: 0 0 10px #00ffcc77;
    }

    .back-btn {
        margin-top: 20px;
        padding: 10px 25px;
        font-size: 18px;
        font-weight: 600;
        border: none;
        border-radius: 10px;
        cursor: pointer;
        background: linear-gradient(135deg, #00eaff, #00ff88);
        color: #000;
        box-shadow: 0 0 15px #00ffeebb;
        transition: 0.3s;
    }

    .back-btn:hover {
        transform: translateY(-3px);
        box-shadow: 0 0 25px #00ffcc, 0 5px 15px rgba(0,0,0,0.5);
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(20px); }
        to   { opacity: 1; transform: translateY(0); }
    }
</style>

</head>
<body>

<div class="msg-box">
    <h1>${msg1}</h1>

    <p>Account Number: ${accNo}</p>
    <p>Deposited Amount: ₹ ${amount}</p>

    <form action="deposite.html">
        <button class="back-btn">Deposit Again</button>
    </form>
</div>

</body>
</html>
