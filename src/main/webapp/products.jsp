<%@ page import="org.json.*,java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Products</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="navbar">
    <h1>🛍 Product Store</h1>

    <!-- 🔎 Search bar -->
    <form action="products" method="get" class="search-bar">
        <input type="text" name="q"
               value="<%= request.getAttribute("query") != null ? request.getAttribute("query") : "" %>"
               placeholder="Search for products...">
        <button type="submit">Search</button>
    </form>

    <a href="cart" class="btn">View Cart</a>
</div>

<div class="product-grid">
<%
    JSONArray products = (JSONArray) request.getAttribute("products");
    if (products != null && products.length() > 0) {
        for (int i = 0; i < products.length(); i++) {
            JSONObject p = products.getJSONObject(i);
%>
    <div class="card">
        <img src="<%= p.getString("thumbnail") %>" alt="Product">
        <h2><%= p.getString("title") %></h2>
        <p class="price">$<%= p.getDouble("price") %></p>
        <a class="btn" href="productDetail?id=<%= p.getInt("id") %>">View</a>
        <a class="btn" href="addToCart?id=<%= p.getInt("id") %>&title=<%= java.net.URLEncoder.encode(p.getString("title"), "UTF-8") %>&price=<%= p.getDouble("price") %>&thumbnail=<%= java.net.URLEncoder.encode(p.getString("thumbnail"), "UTF-8") %>">Add to Cart</a>
    </div>
<%
        }
    } else {
%>
    <p style="text-align:center; width:100%;">No products found!</p>
<% 
    }
%>
</div>
</body>
</html>
