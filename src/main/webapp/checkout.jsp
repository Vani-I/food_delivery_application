<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.Model.Cart"%>
<%@ page import="com.tap.Model.CartItem"%>
<%@ page import="java.util.*"%>
<%
if(session.getAttribute("loggedInUser")==null){

    response.sendRedirect("login.html?action=checkout");
    return;

}
%>


<%
Cart cart=(Cart)session.getAttribute("cart");

if(cart==null || cart.getItems().isEmpty()){
    response.sendRedirect("cart.jsp");
    return;
}

double grandTotal=0;
double deliveryFee=40;
double platformFee=10;

for(CartItem item:cart.getItems().values()){
    grandTotal+=item.getTotalPrice();
}

double finalAmount=grandTotal+deliveryFee+platformFee;
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout | Quick Bite</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Poppins',sans-serif;
}

body{
    background:#0f0f0f;
    color:white;
}

/* NAVBAR */

.navbar{
    background:#141414;
    padding:18px 40px;
    border-bottom:1px solid #252525;
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.logo{
    color:#ff4d4d;
    font-size:30px;
    font-weight:bold;
}

/* BANNER */

.banner{
    width:95%;
    max-width:1200px;
    margin:25px auto;
    height:220px;
    border-radius:25px;

    background:
    linear-gradient(rgba(0,0,0,.65),
    rgba(0,0,0,.65)),
    url('images/ChatGPT Image Jun 28, 2026, 11_25_56 AM.png');

    background-size:cover;
    background-position:center;

    display:flex;
    align-items:center;
    padding:40px;
}

.banner-content h1{
    font-size:48px;
    color:white;
}

.banner-content p{
    margin-top:10px;
    color:#ddd;
    font-size:18px;
}

/* CONTAINER */

.checkout-container{
    width:95%;
    max-width:1200px;
    margin:30px auto;
    background:#181818;
    padding:30px;
    border-radius:20px;
    box-shadow:0 0 20px rgba(0,0,0,.4);
}

.checkout-container h2{
    color:#ff4d4d;
    margin-bottom:20px;
}

/* TABLE */

.summary-table{
    width:100%;
    border-collapse:collapse;
    margin-bottom:30px;
}

.summary-table th{
    background:#ff4d4d;
    color:white;
    padding:15px;
}

.summary-table td{
    padding:15px;
    border-bottom:1px solid #333;
}

.summary-table tr:hover{
    background:#222;
}

/* PRICE BOX */

.price-box{
    background:#202020;
    padding:25px;
    border-radius:15px;
    margin-bottom:30px;
}

.price-box h3{
    margin:10px 0;
}

.final{
    color:#ff4d4d;
    font-size:32px;
    margin-top:15px;
}

/* FORM */

.form-section{
    display:flex;
    flex-direction:column;
    gap:15px;
}

.form-section input,
.form-section textarea,
.form-section select{
    padding:15px;
    border:none;
    border-radius:10px;
    background:#2b2b2b;
    color:white;
    font-size:15px;
}

.form-section textarea{
    height:100px;
    resize:none;
}

.place-btn{
    background:linear-gradient(90deg,#ff4d4d,#ff1f1f);
    color:white;
    border:none;
    padding:15px;
    border-radius:12px;
    font-size:18px;
    cursor:pointer;
    transition:.3s;
}

.place-btn:hover{
    transform:translateY(-2px);
}

/* MOBILE */

@media(max-width:768px){

.banner-content h1{
    font-size:32px;
}

.checkout-container{
    overflow-x:auto;
}
}

</style>

</head>
<body>

<div class="navbar">
    <div class="logo">🍔 Quick Bite</div>
</div>

<div class="banner">
    <div class="banner-content">
        <h1>Checkout</h1>
        <p>Review your order and complete your purchase</p>
    </div>
</div>

<div class="checkout-container">

<h2>🛒 Order Summary</h2>

<table class="summary-table">

<tr>
<th>Item</th>
<th>Quantity</th>
<th>Total Price</th>
</tr>

<%
for(CartItem item:cart.getItems().values()){
%>

<tr>
<td><%=item.getName()%></td>
<td><%=item.getQuantity()%></td>
<td>₹<%=item.getTotalPrice()%></td>
</tr>

<%
}
%>

</table>

<div class="price-box">

<h3>Grand Total : ₹<%=grandTotal%></h3>

<h3>Delivery Fee : ₹<%=deliveryFee%></h3>

<h3>Platform Fee : ₹<%=platformFee%></h3>

<h2 class="final">
Final Amount : ₹<%=finalAmount%>
</h2>

</div>

<form action="PlaceOrderServlet" method="post" class="form-section">

<input type="text"
       name="fullName"
       placeholder="Enter Full Name"
       required>

<input type="text"
       name="phone"
       placeholder="Enter Phone Number"
       required>

<textarea name="address"
          placeholder="Enter Delivery Address"
          required></textarea>

<select name="paymentMode">

<option value="COD">
Cash On Delivery
</option>

<option value="UPI">
UPI Payment
</option>

<option value="CARD">
Credit / Debit Card
</option>

</select>

<button type="submit" class="place-btn">
🚀 Place Order
</button>

</form>

</div>

</body>
</html>