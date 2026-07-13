<%@ page import="com.tap.Model.Cart" %>
<%@ page import="com.tap.Model.CartItem" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Your Cart</title>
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
    border-bottom:1px solid #252525;
    padding:18px 40px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    position:sticky;
    top:0;
    z-index:100;
}

.navbar h1{
    color:#ff4d4d;
    font-size:30px;
    font-weight:700;
}

.navbar a{
    color:white;
    text-decoration:none;
    margin-left:20px;
    padding:10px 18px;
    border-radius:10px;
    transition:.3s;
}

.navbar a:hover{
    background:#ff4d4d;
}

/* CART CONTAINER */

.container{
    width:95%;
    max-width:1200px;
    margin:30px auto;
    background:rgba(255,255,255,.05);
    backdrop-filter:blur(12px);
    border:1px solid rgba(255,255,255,.08);
    border-radius:20px;
    padding:25px;
}

.container h2{
    color:#ff4d4d;
    font-size:32px;
    margin-bottom:25px;
}

/* TABLE */

table{
    width:100%;
    border-collapse:collapse;
    overflow:hidden;
}

table th{
    background:#ff4d4d;
    color:white;
    padding:16px;
    text-align:left;
}

table td{
    padding:16px;
    border-bottom:1px solid rgba(255,255,255,.08);
    color:#ddd;
}

table tr:hover{
    background:rgba(255,255,255,.03);
}

/* QUANTITY */

.qty-controls{
    display:flex;
    align-items:center;
    gap:10px;
}

.qty-btn{
    width:35px;
    height:35px;
    border:none;
    border-radius:50%;
    background:#ff4d4d;
    color:white;
    font-size:18px;
    cursor:pointer;
    transition:.3s;
}

.qty-btn:hover{
    background:#ff6666;
}

.qty-value{
    min-width:30px;
    text-align:center;
    font-size:18px;
    font-weight:600;
    color:white;
}

/* REMOVE BUTTON */

.remove-btn{
    background:#dc3545;
    color:white;
    border:none;
    padding:8px 16px;
    border-radius:8px;
    cursor:pointer;
    transition:.3s;
}

.remove-btn:hover{
    background:#b71c1c;
}

/* TOTAL */

.grand-total{
    text-align:right;
    margin-top:25px;
    font-size:28px;
    font-weight:700;
    color:white;
}

.grand-total span{
    color:#ff4d4d;
}

/* BUTTONS */

.bottom-actions{
    margin-top:30px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    flex-wrap:wrap;
    gap:20px;
}

.add-more-btn{
    text-decoration:none;
    padding:14px 24px;
    border-radius:12px;
    background:transparent;
    color:#ff4d4d;
    border:2px solid #ff4d4d;
    font-weight:600;
    transition:.3s;
}

.add-more-btn:hover{
    background:#ff4d4d;
    color:white;
}

.place-order-btn{
    background:linear-gradient(90deg,#ff4d4d,#ff1f1f);
    color:white;
    border:none;
    padding:14px 28px;
    border-radius:12px;
    font-size:16px;
    font-weight:600;
    cursor:pointer;
    transition:.3s;
}

.place-order-btn:hover{
    transform:translateY(-2px);
}

/* EMPTY CART */

.empty-cart{
    text-align:center;
    padding:100px 20px;
}

.empty-cart h3{
    color:#ff4d4d;
    font-size:36px;
    margin-bottom:15px;
}

.empty-cart p{
    color:#aaa;
    font-size:18px;
    margin-bottom:30px;
}

.go-back-btn{
    text-decoration:none;
    display:inline-block;
    background:linear-gradient(90deg,#ff4d4d,#ff1f1f);
    color:white;
    padding:14px 28px;
    border-radius:12px;
    font-weight:600;
}

/* CART HERO */

.cart-banner{
    width:95%;
    max-width:1200px;
    margin:25px auto;
    height:220px;
    border-radius:25px;

    background:
    linear-gradient(rgba(0,0,0,.70),
    rgba(0,0,0,.70)),
    url('images/ChatGPT Image Jun 28, 2026, 11_25_56 AM.png');

    background-size:cover;
    background-position:center;

    display:flex;
    align-items:center;
    padding:40px;
}

.cart-banner h1{
    font-size:50px;
    color:white;
}

.cart-banner p{
    margin-top:10px;
    color:#ddd;
    font-size:18px;
}

/* MOBILE */

@media(max-width:768px){

.container{
    overflow-x:auto;
}

.bottom-actions{
    flex-direction:column;
}

.cart-banner h1{
    font-size:32px;
}

.navbar{
    padding:15px;
}
}
    </style>
</head>
<body>

<!-- NAVBAR -->
<div class="navbar">
    <h1>🍔 Quick Bite</h1>
    <div>
        <a href="index.jsp">Home</a>
        <a href="logout">Logout</a>
    </div>
</div>

<%
    Cart cart = (Cart) session.getAttribute("cart");
    Integer restaurantId = (Integer) session.getAttribute("restaurantId");
%>

<div class="cart-banner">
    <div>
        <h1>Your Cart</h1>
        <p>Review your delicious items and place your order.</p>
    </div>
</div>

<div class="container">

    <% if (cart != null && !cart.getItems().isEmpty()) { %>

        <h2>🛒 Your Cart</h2>

        <table>
            <tr>
                <th>#</th>
                <th>Item Name</th>
                <th>Price (₹)</th>
                <th>Quantity</th>
                <th>Total (₹)</th>
                <th>Remove</th>
            </tr>

            <%-- ✅ FOR LOOP STARTS HERE --%>
            <%
                int count = 1;
                double grandTotal = 0;
                for (CartItem item : cart.getItems().values()) {
                    grandTotal += item.getTotalPrice();
            %>
            <tr>
                <td><%= count++ %></td>
                <td><%= item.getName() %></td>
                <td>₹<%= item.getPrice() %></td>
                <td>
    <div class="qty-controls">

        <!-- Minus Button -->
        <% if(item.getQuantity() - 1 <= 0) { %>

            <form action="cartServlet" method="post">
                <input type="hidden" name="menuId"
                       value="<%= item.getMenuId() %>">

                <input type="hidden" name="action"
                       value="delete">

                <button type="submit" class="qty-btn">-</button>
            </form>

        <% } else { %>

            <form action="cartServlet" method="post">
                <input type="hidden" name="menuId"
                       value="<%= item.getMenuId() %>">

                <input type="hidden" name="quantity"
                       value="<%= item.getQuantity() - 1 %>">

                <input type="hidden" name="action"
                       value="update">

                <button type="submit" class="qty-btn">-</button>
            </form>

        <% } %>

        <span class="qty-value">
            <%= item.getQuantity() %>
        </span>

        <!-- Plus Button -->
        <form action="cartServlet" method="post">

            <input type="hidden" name="menuId"
                   value="<%= item.getMenuId() %>">

            <input type="hidden" name="quantity"
                   value="<%= item.getQuantity() + 1 %>">

            <input type="hidden" name="action"
                   value="update">

            <button type="submit" class="qty-btn">+</button>

        </form>

    </div>
</td>
                <td>₹<%= item.getTotalPrice() %></td>
                <td>
                    <form action="cartServlet" method="post">
                        <input type="hidden" name="menuId" value="<%= item.getMenuId() %>">
                        <input type="hidden" name="action" value="delete">
                        <button class="remove-btn" type="submit">Remove</button>
                    </form>
                </td>
            </tr>
            <%-- ✅ FOR LOOP ENDS HERE --%>
            <% } %>

        </table>

        <%-- ✅ GRAND TOTAL IS OUTSIDE THE FOR LOOP BUT INSIDE THE IF BLOCK --%>
        <div class="grand-total">
            Grand Total: <span>₹<%= grandTotal %></span>
        </div>


   <div class="bottom-actions">

    <a href="menu?restaurantID=<%= restaurantId %>"
       class="add-more-btn">
        + Add More Items
    </a>

   <%
if(session.getAttribute("loggedInUser")==null){
%>

<a href="login.html?redirect=cart" class="place-order-btn">
    Proceed To Checkout →
</a>

<%
}else{
%>

<a href="checkout.jsp" class="place-order-btn">
    Proceed To Checkout →
</a>

<%
}
%>

</div>

</div>

    <% } else { %>

        <div class="empty-cart">
            <h3>Your cart is empty 🛒</h3>
            <p>Looks like you haven't added anything yet.</p>
            <a href="index.jsp" class="go-back-btn">Browse Restaurants</a>
        </div>

    <% } %>

</div>

</body>
</html>