<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
Integer orderId = (Integer) session.getAttribute("orderId");

if(orderId == null){
    orderId = 0;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmation | Quick Bite</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Poppins',sans-serif;
}

body{
    background:#0f1115;
    color:#fff;
}

/* Navbar */

.navbar{
    background:#161b22;
    padding:18px 40px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    border-bottom:1px solid #2b3138;
}

.logo{
    font-size:30px;
    font-weight:bold;
    color:#ff4d4d;
}

/* Main */

.container{
    min-height:90vh;
    display:flex;
    justify-content:center;
    align-items:center;
}

.card{
    width:500px;
    background:#1b1f27;
    border-radius:20px;
    padding:40px;
    text-align:center;
    box-shadow:0 15px 40px rgba(0,0,0,.4);
}

/* Success Icon */

.success-icon{
    width:100px;
    height:100px;
    margin:auto;
    border-radius:50%;
    background:#22c55e;
    display:flex;
    justify-content:center;
    align-items:center;
    font-size:50px;
    color:white;
}

/* Text */

h1{
    margin-top:25px;
    color:#22c55e;
}

.message{
    margin-top:15px;
    color:#cfcfcf;
    line-height:28px;
}

/* Order Details */

.order-box{
    margin-top:30px;
    background:#252b36;
    padding:20px;
    border-radius:15px;
    text-align:left;
}

.order-box p{
    margin:12px 0;
    font-size:18px;
}

.order-id{
    color:#ff4d4d;
    font-weight:bold;
}

.status{
    color:#22c55e;
    font-weight:bold;
}

/* Button */

.button-group{
    margin-top:35px;
    text-align:center;
}

.btn{
    display:inline-block;
    text-decoration:none;
    padding:14px 30px;
    background:#ff4d4d;
    color:white;
    border-radius:10px;
    font-size:16px;
    font-weight:bold;
    transition:.3s;
}

.btn:hover{
    background:#ff3030;
    transform:translateY(-2px);
}

/* Footer */

.footer{
    margin-top:30px;
    color:#999;
    font-size:14px;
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

    <div class="card">

        <div class="success-icon">
            ✓
        </div>

        <h1>Order Confirmed!</h1>

        <p class="message">
            Thank you for ordering with <b>Quick Bite</b>.<br>
            Your order has been placed successfully and is now being prepared.
        </p>

        <div class="order-box">

            <p>
                <strong>Order ID :</strong>
                <span class="order-id">
                  <%= session.getAttribute("orderId") %>
                </span>
            </p>

            <p>
                <strong>Status :</strong>
                <span class="status">
                    Confirmed
                </span>
            </p>

            <p>
                <strong>Estimated Delivery :</strong>
                30 - 40 Minutes
            </p>

        </div>

        <div class="button-group">

            <a href="index.jsp" class="btn">
                🍽 Continue Shopping
            </a>

        </div>

        <div class="footer">
            Thank you for choosing <b>Quick Bite</b> ❤️
        </div>

    </div>

</div>

</body>
</html>