package com.pack1;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;

public class TransictionDAO {
    static int transactionId = 1001;

    public ArrayList<TransactionBean> transaction(String senderAccNo, String receiverAccNo, double amount) {
        ArrayList<TransactionBean> transactions = new ArrayList<>();

        String selectQuery = "SELECT balance FROM login WHERE aacno = ?";
        String updateSender = "UPDATE login SET balance = balance - ? WHERE aacno = ?";
        String updateReceiver = "UPDATE login SET balance = balance + ? WHERE aacno = ?";
        String insertTransaction = "INSERT INTO transactions(TRANSACTIONID, ACCNO, TRANSACTIONTIME, AMOUNT) VALUES(?,?,?,?)";

        try (
        		Connection con = DBConnection.connect();
             PreparedStatement pstmtSelect = con.prepareStatement(selectQuery);
             PreparedStatement pstmtUpdateSender = con.prepareStatement(updateSender);
             PreparedStatement pstmtUpdateReceiver = con.prepareStatement(updateReceiver);
             PreparedStatement pstmtInsert = con.prepareStatement(insertTransaction)) {

            con.setAutoCommit(false); // start transaction

            // Check sender balance
            pstmtSelect.setString(1, senderAccNo);
            ResultSet rsSender = pstmtSelect.executeQuery();

            if (!rsSender.next()) 
            {
                System.out.println("Sender account not found");
                return transactions;
            }

            double senderBalance = rsSender.getDouble("balance");
            if (senderBalance < amount) 
            {
                System.out.println("Insufficient balance");
                return transactions;
            }

            // Debit sender
            pstmtUpdateSender.setDouble(1, amount);
            pstmtUpdateSender.setString(2, senderAccNo);
            pstmtUpdateSender.executeUpdate();

            // Credit receiver
            pstmtUpdateReceiver.setDouble(1, amount);
            pstmtUpdateReceiver.setString(2, receiverAccNo);
            pstmtUpdateReceiver.executeUpdate();

            Date today = Date.valueOf(LocalDate.now());

            // Insert sender transaction (debit)
            pstmtInsert.setInt(1, transactionId++);
            pstmtInsert.setString(2, senderAccNo);
            pstmtInsert.setDate(3, today);
            pstmtInsert.setDouble(4, amount);
            pstmtInsert.executeUpdate();

            transactions.add(new TransactionBean(senderAccNo, amount, transactionId - 1, today));

            // Insert receiver transaction (credit)
            pstmtInsert.setInt(1, transactionId++);
            pstmtInsert.setString(2, receiverAccNo);
            pstmtInsert.setDate(3, today);
            pstmtInsert.setDouble(4, amount);
            pstmtInsert.executeUpdate();

            transactions.add(new TransactionBean(receiverAccNo, amount, transactionId - 1, today));

            con.commit(); // commit transaction
            System.out.println("Transaction successful");

        } catch (Exception e) 
        {
            e.printStackTrace();
        }

        return transactions;
    }
}
