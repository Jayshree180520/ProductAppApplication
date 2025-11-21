<%@ page import="org.json.*" %>

<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Product Detail</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%
    JSONObject product = (JSONObject) request.getAttribute("product");
%>
<div class="navbar">
    <a href="products" class="btn">⬅ Back</a>
    <a href="cart" class="btn">Cart</a>
</div>

<div class="product-detail">
    <img src="<%= product.getString("thumbnail") %>" alt="Product"/>
    <div>
        <h1><%= product.getString("title") %></h1>
        <p><%= product.getString("description") %></p>
        <p class="price">$<%= product.getDouble("price") %></p>
        <a class="btn" href="addToCart?id=<%= product.getInt("id") %>&title=<%= java.net.URLEncoder.encode(product.getString("title"), "UTF-8") %>&price=<%= product.getDouble("price") %>&thumbnail=<%= java.net.URLEncoder.encode(product.getString("thumbnail"), "UTF-8") %>">Add to Cart</a>
    </div>
</div>
</body>
</html>
