<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.tap.Model.OrderItem"%>

<%
List<OrderItem> items = (List<OrderItem>)request.getAttribute("items");

if(items == null){
    response.sendRedirect("orderHistory.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Items</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    background:#121212;
    color:#e0e0e0;
}

.container{
    width:90%;
    max-width:1100px;
    margin:40px auto;
}

h1{
    text-align:center;
    color:#ff4d5a;
    margin-bottom:30px;
}

/* Table */
table{
    width:100%;
    border-collapse:collapse;
    background:#1e1e1e;
    box-shadow:0 5px 15px rgba(0,0,0,.5);
    border-radius:10px;
    overflow:hidden;
}

th{
    background:#ff4d5a;
    color:white;
    padding:15px;
}

td{
    padding:15px;
    text-align:center;
    border-bottom:1px solid #333;
    color:#e0e0e0;
}

tr:hover{
    background:#2a2a2a;
}

/* Image */
img{
    width:100px;
    height:80px;
    border-radius:10px;
    object-fit:cover;
    border:1px solid #333;
}

/* Button */
.back-btn{
    display:inline-block;
    margin-top:25px;
    padding:12px 25px;
    background:#ff4d5a;
    color:white;
    text-decoration:none;
    border-radius:8px;
    transition:0.3s;
}

.back-btn:hover{
    background:#e63747;
}

</style>

</head>

<body>

<div class="container">

<h1>Order Items</h1>

<table>

<tr>
<th>Image</th>
<th>Item Name</th>
<th>Quantity</th>
<th>Price</th>
<th>Total Price</th>
</tr>

<%
for(OrderItem item : items){
%>

<tr>

<td>
<img src="<%=item.getImagePath()%>" alt="Food">
</td>

<td>
<%=item.getItemName()%>
</td>

<td>
<%=item.getQuantity()%>
</td>

<td>
₹<%=item.getPrice()%>
</td>

<td>
₹<%=item.getTotalPrice()%>
</td>

</tr>

<%
}
%>

</table>

<a href="OrderHistoryServlet" class="back-btn">
← Back to Order History
</a>

</div>

</body>
</html>