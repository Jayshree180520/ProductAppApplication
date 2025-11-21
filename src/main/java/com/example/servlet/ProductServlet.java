package com.example.servlet;
import javax.servlet.*;
import java.io.*;
import java.net.*;
import org.json.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//http://localhost:8080/ProductAppApplication/products
	
@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String query = request.getParameter("q"); // search input
        String apiUrl;

        if (query != null && !query.trim().isEmpty()) {
            apiUrl = "https://dummyjson.com/products/search?q=" + URLEncoder.encode(query, "UTF-8");
        } else {
            apiUrl = "https://dummyjson.com/products";
        }

        // Call API
        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line);
        }
        br.close();

        JSONObject json = new JSONObject(sb.toString());
        JSONArray products = json.getJSONArray("products");

        request.setAttribute("products", products);
        request.setAttribute("query", query); // keep the typed search word
        RequestDispatcher rd = request.getRequestDispatcher("products.jsp");
        rd.forward(request, response);
    }
}
