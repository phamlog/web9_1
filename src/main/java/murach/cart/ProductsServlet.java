package murach.cart;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import murach.business.Product;
import murach.data.ProductIO;
import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name="ProductsServlet", urlPatterns={"/loadProducts"})
public class ProductsServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

    ServletContext sc = getServletContext();
    ArrayList<Product> products = ProductIO.getProducts(sc);

    request.getSession().setAttribute("products", products);
    sc.getRequestDispatcher("/index.jsp").forward(request, response);
  }
}
