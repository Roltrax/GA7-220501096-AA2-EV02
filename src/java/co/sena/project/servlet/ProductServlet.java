/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.sena.project.servlet;

/**
 *
 * @author DEWIN
 */
import co.sena.project.model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "ProductServlet", urlPatterns = {"/product"})
public class ProductServlet extends HttpServlet {

    // Key para la lista en el ServletContext
    private static final String ATTR_PRODUCTS = "products";
    private static final String ATTR_NEXT_ID = "nextId";

    @Override
    public void init() throws ServletException {
        super.init();
        // Inicializar lista en context si no existe
        if (getServletContext().getAttribute(ATTR_PRODUCTS) == null) {
            getServletContext().setAttribute(ATTR_PRODUCTS, new ArrayList<Product>());
            getServletContext().setAttribute(ATTR_NEXT_ID, Integer.valueOf(1));
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Maneja listar y eliminar vía parámetros
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            String idStr = request.getParameter("id");
            if (idStr != null) {
                int id = Integer.parseInt(idStr);
                deleteProduct(id);
            }
            response.sendRedirect(request.getContextPath() + "/products.jsp");
            return;
        }

        // Por defecto, redirige a la página de productos
        request.getRequestDispatcher("/products.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Maneja creación de producto con POST desde form.jsp
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("name");
        String priceStr = request.getParameter("price");
        String stockStr = request.getParameter("stock");

        // Validaciones sencillas
        if (name == null || name.trim().isEmpty()) {
            request.setAttribute("error", "El nombre es obligatorio.");
            request.getRequestDispatcher("/form.jsp").forward(request, response);
            return;
        }

        double price = 0.0;
        int stock = 0;
        try {
            price = Double.parseDouble(priceStr);
        } catch (Exception e) {
            price = 0.0;
        }
        try {
            stock = Integer.parseInt(stockStr);
        } catch (Exception e) {
            stock = 0;
        }

        List<Product> products = getProductsList();
        int nextId = (Integer) getServletContext().getAttribute(ATTR_NEXT_ID);

        Product p = new Product(nextId, name, price, stock);
        products.add(p);

        // Incrementar el id siguiente
        getServletContext().setAttribute(ATTR_NEXT_ID, Integer.valueOf(nextId + 1));

        // Redirigir al listado
        response.sendRedirect(request.getContextPath() + "/products.jsp");
    }

    @SuppressWarnings("unchecked")
    private List<Product> getProductsList() {
        return (List<Product>) getServletContext().getAttribute(ATTR_PRODUCTS);
    }

    private void deleteProduct(int id) {
        List<Product> products = getProductsList();
        products.removeIf(p -> p.getId() == id);
    }
}