<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, com.tap.Model.Restaurant" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quick Bite - Food Delivery</title>

<link rel="preconnect" href="https://fonts.googleapis.com">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">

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

nav{
    position:sticky;
    top:0;
    z-index:1000;
    background:#141414;
    padding:18px 60px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    border-bottom:1px solid #252525;
}

.logo{
    font-size:30px;
    font-weight:700;
    color:#ff4d4d;
}

.nav-links{
    display:flex;
    align-items:center;
    gap:15px;
}

.nav-links a{
    text-decoration:none;
    color:white;
    padding:10px 18px;
    border-radius:10px;
    transition:0.3s;
}

.nav-links a:hover{
    background:#ff4d4d;
}

.btn-signup{
    background:#ff4d4d;
}

.btn-signup:hover{
    background:#ff6666 !important;
}

/* HERO */

/* HERO */

.hero{
    width:95%;
    margin:25px auto;
    min-height:500px;
    border-radius:25px;
    overflow:hidden;
    position:relative;

    background-image:url("images/ChatGPT Image Jun 28, 2026, 11_25_56 AM.png");
    background-size:cover;
     filter:brightness(0.60);
    background-position:center;
    background-repeat:no-repeat;

    display:flex;
    align-items:center;
    padding:60px;
}

.hero::before{
    content:"";
    position:absolute;
    inset:0;
    background:rgba(0,0,0,0,45);
    z-index:1;
}

.hero-content{
    position:relative;
    z-index:2;
    max-width:600px;
}

.hero h1{
    font-size:60px;
    line-height:72px;
    color:#f5f5f5;
    font-weight:700;
     text-shadow:
        0 2px 8px rgba(0,0,0,0.8),
        0 0 20px rgba(255,255,255,0.15);
}

.hero span{
    color:#ff4d4d;
      text-shadow:
        0 2px 8px rgba(0,0,0,0.8),
        0 0 18px rgba(255,77,77,0.5);
}

.hero p{
    margin-top:18px;
    color:#d0d0d0;
    font-size:18px;
    line-height:30px;
    text-shadow:0 2px 6px rgba(0,0,0,0.8);
}

.hero-btn{
    display:inline-block;
    margin-top:30px;
    padding:15px 35px;
    background:#ff4d4d;
    color:#fff;
    text-decoration:none;
    border-radius:10px;
    font-weight:600;
    transition:.3s;
    position:relative;
    z-index:2;
    box-shadow:0 8px 25px rgba(255,77,77,0.45);
}

.hero-btn:hover{
    background:#ff6666;
        box-shadow:0 12px 35px rgba(255,77,77,0.6);
    transform:translateY(-3px);
}


/* FEATURES */

.features{
    width:90%;
    margin:40px auto;
    display:grid;
    grid-template-columns:repeat(auto-fit,minmax(250px,1fr));
    gap:20px;
}

.feature-box{
    background:#181818;
    padding:25px;
    border-radius:20px;
    text-align:center;
    border:1px solid #252525;
}

.feature-box h3{
    color:#ff4d4d;
    margin-bottom:10px;
}

/* TITLE */

.section-title{
    text-align:center;
    margin-top:40px;
    font-size:35px;
    color:#ff4d4d;
}

/* RESTAURANT GRID */

.restaurant-grid{
    width:95%;
    margin:40px auto;
    display:grid;
    grid-template-columns:repeat(auto-fill,minmax(280px,1fr));
    gap:25px;
}

/* CARD */

.restaurant-card{
    background:rgba(255,255,255,0.05);
    backdrop-filter:blur(10px);
    border:1px solid rgba(255,255,255,0.08);
    border-radius:20px;
    overflow:hidden;
    transition:.4s;
}

.restaurant-card:hover{
    transform:translateY(-10px);
    box-shadow:0 15px 30px rgba(255,77,77,.25);
}

.card-img-wrap{
    height:220px;
    overflow:hidden;
}

.card-img-wrap img{
    width:100%;
    height:100%;
    object-fit:cover;
    transition:.4s;
}

.restaurant-card:hover img{
    transform:scale(1.1);
}

.card-body{
    padding:18px;
}

.card-name{
    font-size:20px;
    font-weight:600;
}

.card-cuisine{
    margin-top:8px;
    color:#bbbbbb;
}

.card-meta{
    margin-top:15px;
    display:flex;
    justify-content:space-between;
    color:#ffcc00;
    font-size:14px;
}

/* FOOTER BANNER */

.delivery-banner{
    width:90%;
    margin:50px auto;
    background:linear-gradient(90deg,#ff4d4d,#ff1f1f);
    padding:35px;
    border-radius:20px;
    text-align:center;
}

.delivery-banner h2{
    margin-bottom:10px;
}

/* MOBILE */

@media(max-width:768px){

nav{
    padding:15px;
    flex-direction:column;
    gap:15px;
}

.hero{
    padding:30px;
    min-height:350px;
}

.hero h1{
    font-size:40px;
    line-height:50px;
}

.restaurant-grid{
    grid-template-columns:1fr;
}

}

</style>
</head>

<body>

<!-- NAVBAR -->

<nav>

<div class="logo">🍔 Quick Bite</div>

<div class="nav-links">
<a href="#">Home</a>
<a href="login.html">Login</a>
<a href="register.html" class="btn-signup">Sign Up</a>
<a href="cart.jsp">🛒 Cart</a>
<a href="OrderHistoryServlet">Order History</a>
</div>

</nav>

<!-- HERO SECTION -->

<section class="hero">

<div class="hero-content">

<h1>
Hungry?
<br>
<span>We've Got You Covered</span>
</h1>

<p>
Order delicious food from the best restaurants near you.
Fast delivery, great discounts and amazing taste.
</p>

<a href="#restaurants" class="hero-btn">
Explore Restaurants
</a>

</div>

</section>

<!-- FEATURES -->

<section class="features">

<div class="feature-box">
<h3>⚡ Fast Delivery</h3>
<p>Food delivered in 30 minutes.</p>
</div>

<div class="feature-box">
<h3>⭐ Top Restaurants</h3>
<p>Highly rated restaurants near you.</p>
</div>

<div class="feature-box">
<h3>🎁 Best Offers</h3>
<p>Exclusive discounts every day.</p>
</div>

</section>

<h2 class="section-title" id="restaurants">
Top Restaurants Near You
</h2>

<!-- RESTAURANTS -->

<div class="restaurant-grid">

<%
List<Restaurant> allRestaurants =
(List<Restaurant>)request.getAttribute("allRestaurants");

if(allRestaurants!=null && !allRestaurants.isEmpty()){

for(Restaurant restaurant : allRestaurants){
%>

<a href="menu?restaurantID=<%=restaurant.getRestaurantId()%>"
style="text-decoration:none;color:white;">

<div class="restaurant-card">

<div class="card-img-wrap">
<img src="<%=restaurant.getImage()%>" alt="">
</div>

<div class="card-body">

<div class="card-name">
<%=restaurant.getRestaurantName()%>
</div>

<div class="card-cuisine">
<%=restaurant.getCuisineType()%>
</div>

<div class="card-meta">
<span>⭐ <%=restaurant.getRatings()%></span>
<span>⏱ <%=restaurant.getDeliveryTimings()%></span>
</div>

<div style="margin-top:10px;color:#ff4d4d;font-weight:600;">
<%=restaurant.getDiscount()%>
</div>

</div>

</div>

</a>

<%
}
}
else{
%>

<h3 style="text-align:center;">
No Restaurants Available
</h3>

<%
}
%>

</div>

<!-- DELIVERY BANNER -->

<div class="delivery-banner">

<h2>🚀 Fast Delivery At Your Doorstep</h2>

<p>
500+ Restaurants | 50K+ Customers |
30 Min Average Delivery Time
</p>

</div>

</body>
</html>