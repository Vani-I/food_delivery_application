<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.tap.Model.Order" %>

<%
List<Order> orders = (List<Order>) request.getAttribute("orders");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order History | Quick Bite</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    background:#111;
    color:white;
}

.navbar{
    background:#1b1b1b;
    padding:18px 40px;
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.logo{
    color:#ff4d4d;
    font-size:30px;
    font-weight:bold;
}

.container{
    width:90%;
    margin:40px auto;
}

h1{
    color:#ff4d4d;
    margin-bottom:25px;
}

table{
    width:100%;
    border-collapse:collapse;
    background:#1c1c1c;
}

th{
    background:#ff4d4d;
    color:white;
    padding:15px;
}

td{
    padding:15px;
    text-align:center;
    border-bottom:1px solid #333;
}

tr:hover{
    background:#262626;
}

.view-btn{

    text-decoration:none;
    background:#ff4d4d;
    color:white;
    padding:8px 18px;
    border-radius:8px;
}

.view-btn:hover{

    background:#ff3333;
}

.back-btn{

    display:inline-block;
    margin-top:30px;
    text-decoration:none;
    background:#ff4d4d;
    color:white;
    padding:12px 25px;
    border-radius:10px;
}

.empty{

    text-align:center;
    margin-top:80px;
}

</style>

</head>

<body>

<div class="navbar">

<div class="logo">
🍔 Quick Bite
</div>

</div>

<div class="container">

<h1>Your Order History</h1>

<%
if(orders!=null && !orders.isEmpty()){
%>

<table>

<tr>

<th>Order ID</th>
<th>Date</th>
<th>Payment</th>
<th>Status</th>
<th>Total</th>
<th>Items</th>

</tr>

<%

for(Order order:orders){

%>

<tr>

<td>
<%=order.getOrderId()%>
</td>

<td>
<%=order.getOrderDate()%>
</td>

<td>
<%=order.getPaymentMode()%>
</td>

<td>
<%=order.getStatus()%>
</td>

<td>
₹<%=order.getTotalAmount()%>
</td>

<td>

<a class="view-btn"
href="OrderItemsServlet?orderId=<%=order.getOrderId()%>">

View Items

</a>

</td>

</tr>

<%
}
%>

</table>

<%
}
else{
%>

<div class="empty">

<h2>No Orders Found</h2>

<br>

<p>You haven't placed any orders yet.</p>

</div>

<%
}
%>

<a href="index.jsp" class="back-btn">
← Back to Home
</a>

</div>

</body>
</html>