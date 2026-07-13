<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@
page import="java.util.List, com.tap.Model.Menu"
 %>
 
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Quick Bite - Menu</title>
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

nav{
    position:sticky;
    top:0;
    z-index:1000;
    background:#141414;
    padding:18px 40px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    border-bottom:1px solid #252525;
}

.logo{
    font-size:28px;
    font-weight:700;
    color:#ff4d4d;
}

.nav-links a{
    text-decoration:none;
    color:white;
    padding:10px 18px;
    border-radius:10px;
    transition:.3s;
}

.nav-links a:hover{
    background:#ff4d4d;
}

.hero-banner{
    width:95%;
    margin:25px auto;
    height:280px;
    border-radius:25px;
    overflow:hidden;

    background:
    linear-gradient(rgba(0,0,0,.75),
    rgba(0,0,0,.75)),
    url('images/ChatGPT Image Jun 28, 2026, 11_25_56 AM.png');

    background-size:cover;
    background-position:center;

    display:flex;
    align-items:center;
    padding:50px;
}

.hero-content h1{
    font-size:52px;
    color:white;
}

.hero-content p{
    margin-top:15px;
    font-size:18px;
    color:#d0d0d0;
}

.menu-grid{
    width:95%;
    margin:30px auto;
    display:grid;
    grid-template-columns:repeat(auto-fill,minmax(280px,1fr));
    gap:25px;
}

.menu-card{
    background:rgba(255,255,255,.05);
    backdrop-filter:blur(12px);
    border:1px solid rgba(255,255,255,.08);
    border-radius:20px;
    overflow:hidden;
    transition:.4s;
}

.menu-card:hover{
    transform:translateY(-10px);
    box-shadow:0 15px 30px rgba(255,77,77,.25);
}

.menu-img-wrap{
    width:100%;
    height:220px;
    overflow:hidden;
    background:#1a1a1a;
}

.menu-img-wrap img{
    width:100%;
    height:100%;
    object-fit:cover;
    transition:.4s;
}

.menu-card:hover img{
    transform:scale(1.1);
}

.menu-card-body{
    padding:18px;
}

.menu-item-name{
    font-size:20px;
    font-weight:600;
    color:white;
}

.menu-item-rating{
    margin-top:8px;
    color:#ffcc00;
}

.rating-count{
    color:#999;
}

.menu-item-desc{
    margin-top:10px;
    color:#c0c0c0;
    line-height:1.6;
}

.menu-card-footer{
    padding:18px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    border-top:1px solid rgba(255,255,255,.08);
}

.menu-price{
    color:white;
    font-size:20px;
    font-weight:700;
}

.original{
    color:#888;
    text-decoration:line-through;
}

.add-btn{
    background:#ff4d4d;
    color:white;
    border:none;
    padding:10px 18px;
    border-radius:10px;
    cursor:pointer;
    font-weight:600;
}

.add-btn:hover{
    background:#ff6666;
}

.counter{
    display:none;
    align-items:center;
    gap:12px;
    background:#ff4d4d;
    border-radius:10px;
    padding:8px 14px;
}

.counter.visible{
    display:flex;
}

.counter-btn{
    background:none;
    border:none;
    color:white;
    font-size:20px;
    cursor:pointer;
}

.counter-num{
    color:white;
    font-weight:700;
}

.cart-bar{
    position:fixed;
    bottom:20px;
    left:50%;
    transform:translateX(-50%);
    background:linear-gradient(90deg,#ff4d4d,#ff1f1f);
    color:white;
    padding:16px 30px;
    border-radius:15px;
    display:none;
    align-items:center;
    justify-content:space-between;
    min-width:350px;
    box-shadow:0 10px 30px rgba(255,77,77,.4);
}

.cart-bar.visible{
    display:flex;
}

.empty-menu{
    text-align:center;
    color:#aaa;
    padding:80px;
}

@media(max-width:768px){

.hero-content h1{
    font-size:38px;
}

.menu-grid{
    grid-template-columns:1fr;
}

nav{
    padding:15px;
}
}
</style>
</head>

<body>

<!-- NAV -->
<nav>
  <div class="logo">Quick Bite</div>
  <div class="nav-links">
    <a href="index.jsp" class="btn-back">&#8592; Back</a>
  </div>
</nav>
     
<%
List<Menu> allMenus =(List<Menu>)request.getAttribute("allMenus");
if(allMenus != null){
    if(!allMenus.isEmpty()){
%>

<div class="hero-banner">
    <div class="hero-content">
        <h1>Delicious Food Delivered Fast</h1>
        <p>
            Explore dishes from your favourite restaurant.
            Fresh ingredients, amazing taste and fast delivery.
        </p>
    </div>
</div>

<div class="menu-grid">

<%
        for(Menu menu : allMenus){
%>

  <div class="menu-card">
      <div class="menu-img-wrap">
        <img src="<%= menu.getImage() %>" alt="<%= menu.getMenuName() %>" />
      </div>

      <div class="menu-card-body">
        <div class="menu-item-name"><%= menu.getMenuName() %></div>

        <div class="menu-item-rating">
          <span class="star-icon">&#9733;</span>
          <%= menu.getRating() %>
          <span class="rating-count">(<%= menu.getRatingCount() %> ratings)</span>
        </div>

        <div class="menu-item-desc"><%= menu.getAboutDish() %></div>
      </div>

      <div class="menu-card-footer">
        <div class="menu-price">
          &#8377; <%= menu.getMenuPrice() %>
          <span class="original">&#8377;<%= menu.getOriginalPrice() %></span>
        </div>


        <form action= "cartServlet">
        
            <input type = "hidden" name="menuId" value="<%=menu.getMenuId() %>">
            <input type = "hidden" name="restaurantId" value="<%=menu.getRestaurantId() %>">
            <input type = "hidden" name="quantity" value="1">
            <input type = "hidden" name="action" value="add">
            <button class="add-btn" onclick="handleAdd(this)">ADD TO CART</button>          
        </form>

        <div class="counter">
          <button class="counter-btn" onclick="decrement(this)">&#8722;</button>
          <span class="counter-num">1</span>
          <button class="counter-btn" onclick="increment(this)">&#43;</button>
        </div>
      </div>
  </div>

<%
        }
%>

</div> <!-- IMPORTANT GRID CLOSE -->

<%
    } else {
%>
    <h2 style="padding:20px;">No menu data found</h2>
<%
    }
} else {
%>
    <h2 style="padding:20px;">Menu list is null</h2>
<%
}
%>
   
<!-- FLOATING CART BAR -->
<div class="cart-bar" id="cartBar">
  <div>
    <span id="cartCount">0</span> item(s) added
  </div>
  <div class="cart-bar-right">View Cart &#8594;</div>
</div>

<script>
  var totalItems = 0;

  function handleAdd(btn) {
    var footer = btn.parentElement;
    var counter = footer.querySelector('.counter');
    btn.style.display = 'none';
    counter.classList.add('visible');
    totalItems++;
    updateCart();
  }

  function increment(btn) {
    var num = btn.parentElement.querySelector('.counter-num');
    num.textContent = parseInt(num.textContent) + 1;
    totalItems++;
    updateCart();
  }

  function decrement(btn) {
    var counter = btn.parentElement;
    var num = counter.querySelector('.counter-num');
    var current = parseInt(num.textContent);
    if (current > 1) {
      num.textContent = current - 1;
      totalItems--;
    } else {
      var footer = counter.parentElement;
      var addBtn = footer.querySelector('.add-btn');
      counter.classList.remove('visible');
      addBtn.style.display = 'block';
      totalItems--;
    }
    updateCart();
  }

  function updateCart() {
    var bar = document.getElementById('cartBar');
    var count = document.getElementById('cartCount');
    count.textContent = totalItems;
    if (totalItems > 0) {
      bar.classList.add('visible');
    } else {
      bar.classList.remove('visible');
    }
  }
</script>

</body>
</html>