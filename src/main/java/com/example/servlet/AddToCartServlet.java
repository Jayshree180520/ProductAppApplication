package com.example.servlet;
import org.json.JSONObject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.util.*;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, java.io.IOException {
        
        String id = request.getParameter("id");
        String title = request.getParameter("title");
        String price = request.getParameter("price");
        String thumbnail = request.getParameter("thumbnail");

        if (id == null) {
            response.sendRedirect("products");
            return;
        }

        HttpSession session = request.getSession();
        List<JSONObject> cart = (List<JSONObject>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        JSONObject product = new JSONObject();
        product.put("id", id);
        product.put("title", title);
        product.put("price", Double.parseDouble(price));
        product.put("thumbnail", thumbnail);

        cart.add(product);

        session.setAttribute("cart", cart);
        response.sendRedirect("cart");
    }
}

