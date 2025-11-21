package com.example.servlet;
import java.io.*;
import java.net.*;
import org.json.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/productDetail")
public class ProductDetailServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        if(id == null) {
            response.sendRedirect("products");
            return;
        }

        URL url = new URL("https://dummyjson.com/products/" + id);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String line;
        while((line = br.readLine()) != null) {
            sb.append(line);
        }
        br.close();

        JSONObject product = new JSONObject(sb.toString());

        request.setAttribute("product", product);
        RequestDispatcher rd = request.getRequestDispatcher("productDetail.jsp");
        rd.forward(request, response);
    }
}

