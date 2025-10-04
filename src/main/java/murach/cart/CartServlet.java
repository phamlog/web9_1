package murach.cart;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

import murach.business.Cart;
import murach.business.LineItem;
import murach.business.Product;
import murach.data.ProductIO;

public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext sc = getServletContext();
        HttpSession session = request.getSession();

        String action = request.getParameter("action");
        if (action == null) action = "shop";

        String url = "/index.jsp";

        if ("shop".equals(action)) {
            url = "/index.jsp";

        } else if ("cart".equals(action)) {
            String productCode = request.getParameter("productCode");
            String quantityString = request.getParameter("quantity");

            int quantity = 1;
            try {
                if (quantityString != null) {
                    quantity = Math.max(0, Integer.parseInt(quantityString));
                }
            } catch (NumberFormatException e) {
                quantity = 1;
            }

            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) cart = new Cart();

            Product product = ProductIO.getProduct(productCode, sc);
            if (product != null) {
                LineItem item = new LineItem();
                item.setProduct(product);
                item.setQuantity(quantity);

                if (quantity > 0) cart.addItem(item);
                else cart.removeItem(item);
            }

            session.setAttribute("cart", cart);
            url = "/cart.jsp";

        } else if ("checkout".equals(action)) {
            url = "/checkout.jsp";
        }

        sc.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }
}
