package com.example.servlet;
import org.json.JSONObject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.util.*;

@WebServlet("/removeFromCart")
public class RemoveFromCartServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, java.io.IOException {
        
        String id = request.getParameter("id");

        HttpSession session = request.getSession();
        List<JSONObject> cart = (List<JSONObject>) session.getAttribute("cart");

        if(cart != null && id != null){
            cart.removeIf(item -> item.getString("id").equals(id));
            session.setAttribute("cart", cart);
        }

        response.sendRedirect("cart");
    }
}
