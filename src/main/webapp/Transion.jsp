<%@ page import="java.util.ArrayList" %>
<%@ page import="com.pack1.TransactionBean" %>

<%
    ArrayList<TransactionBean> transactions =
            (ArrayList<TransactionBean>) request.getAttribute("transactions");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Transaction Details</title>

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            margin: 0;
            background: linear-gradient(135deg, #1e3c72, #2a5298);
            color: #fff;
            display: flex;
            justify-content: center;
            align-items: flex-start;
            min-height: 100vh;
            padding-top: 40px;
        }

        .container {
            width: 85%;
            max-width: 900px;
            background: rgba(255, 255, 255, 0.15);
            backdrop-filter: blur(10px);
            border-radius: 15px;
            padding: 25px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.4);
            animation: fadeIn 0.8s ease-in-out;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: scale(0.95); }
            to { opacity: 1; transform: scale(1); }
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #00eaff;
            text-shadow: 0 0 10px #00eaff;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin: 0 auto;
            overflow: hidden;
            border-radius: 10px;
        }

        th {
            background: linear-gradient(90deg, #00c6ff, #0072ff);
            color: white;
            padding: 12px;
            font-size: 16px;
        }

        td {
            padding: 12px;
            background: rgba(255,255,255,0.12);
            color: #fff;
            text-align: center;
            border-bottom: 1px solid rgba(255,255,255,0.2);
        }

        tr:hover td {
            background: rgba(255,255,255,0.25);
        }

        .no-records {
            text-align: center;
            font-size: 20px;
            margin-top: 20px;
            color: #ffcccc;
        }
    </style>
</head>

<body>

<div class="container">
    <h2>📊 Transaction Details</h2>

    <% if (transactions != null && !transactions.isEmpty()) { %>

    <table>
        <tr>
            <th>Transaction ID</th>
            <th>Account No</th>
            <th>Amount</th>
            <th>Date & Time</th>
        </tr>

        <% for (TransactionBean t : transactions) { %>
        <tr>
            <td><%= t.getTransactionId() %></td>
            <td><%= t.getAccNo() %></td>
            <td>₹<%= t.getAmount() %></td>
            <td><%= t.getTransactionTime() %></td>
        </tr>
        <% } %>

    </table>

    <% } 
    else { %>

        <p class="no-records">❌ No transaction records available.</p>

    <% } %>
</div>

</body>
</html>
