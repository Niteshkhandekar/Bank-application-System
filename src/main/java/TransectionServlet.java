//package com.pack1;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.ArrayList;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/t")
//public class TransectionServlet extends HttpServlet {
//
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
//        res.setContentType("text/html");
//        PrintWriter pw = res.getWriter();
//
//        try {
//            // ✅ Read parameters safely
//            String senderAccNo = req.getParameter("senderAccNo");
//            String receiverAccNo = req.getParameter("receiverAccNo");
//            String transferAmtStr = req.getParameter("transferAmt");
//
//            // ✅ Null or empty check
//            if (senderAccNo == null || receiverAccNo == null || transferAmtStr == null ||
//                senderAccNo.trim().isEmpty() || receiverAccNo.trim().isEmpty() || transferAmtStr.trim().isEmpty()) {
//
//                pw.println("<h2 style='color:red; text-align:center;'>❌ All fields are required!</h2>");
//                pw.println("<a href='transion.html'>Back to Transfer Page</a>");
//                return;
//            }
//
//            // ✅ Parse transfer amount safely
//            double transferAmt = 0;
//            try {
//                transferAmt = Double.parseDouble(transferAmtStr.trim());
//            } catch (NumberFormatException e) {
//                pw.println("<h2 style='color:red; text-align:center;'>❌ Invalid amount entered!</h2>");
//                pw.println("<a href='transion.html'>Back to Transfer Page</a>");
//                return;
//            }
//
//            // ✅ Perform transaction
//            TransictionDAO dao = new TransictionDAO();
//            ArrayList<TransactionBean> transactions = dao.transaction(senderAccNo.trim(), receiverAccNo.trim(), transferAmt);
//
//            pw.println("<html><body style='text-align:center; font-family:Arial;'>");
//
//            if (!transactions.isEmpty()) {
//                pw.println("<h2 style='color:green;'>✅ Transaction Successful!</h2>");
//                pw.println("<p>Amount ₹" + transferAmt + " transferred from account " + senderAccNo + " to account " + receiverAccNo + ".</p>");
//
//                // Pass transactions to JSP
//                req.setAttribute("transactions", transactions);
//                RequestDispatcher rd = req.getRequestDispatcher("Transion.jsp");
//                rd.include(req, res);
//
//            } else {
//                pw.println("<h2 style='color:red;'>❌ Transaction Failed!</h2>");
//                pw.println("<p>Either insufficient balance or account not found.</p>");
//            }
//
//            pw.println("<br><a href='transion.html'>Back to Transfer Page</a>");
//            pw.println("</body></html>");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            pw.println("<h2 style='color:red; text-align:center;'>❌ Error occurred during transaction!</h2>");
//            pw.println("<a href='transion.html'>Back to Transfer Page</a>");
//        }
//    }
//}
