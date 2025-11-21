<%@ page import="java.util.*,org.json.*" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Your Cart</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="navbar">
    <h1>🛒 Your Cart</h1>
    <a href="products" class="btn">Continue Shopping</a>
</div>

<div class="cart-container">
<%
    List<JSONObject> cart = (List<JSONObject>) request.getAttribute("cart");
    double total = 0;

    if(cart == null || cart.size() == 0){
%>
    <p>Your cart is empty.</p>
<%
    } else {
        for(JSONObject item : cart){
            double price = item.getDouble("price");
            total += price;
%>
    <div class="cart-item">
        <img src="<%= item.getString("thumbnail") %>" alt="Product"/>
        <div>
            <h2><%= item.getString("title") %></h2>
            <p class="price">$<%= price %></p>
            <a class="btn-remove" href="removeFromCart?id=<%= item.getString("id") %>">Remove</a>
        </div>
    </div>
<%
        }
    }
%>
</div>

<% if(cart != null && cart.size() > 0){ %>
    <div class="cart-total">
        <h2>Total: $<%= total %></h2>
        <a href="#" class="btn">Proceed to Checkout</a>
    </div>
<% } %>
</body>
</html>
