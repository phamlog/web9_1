package murach.email;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import murach.business.User;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "join";

        String url = "/index.jsp";

        if ("join".equals(action)) {
            url = "/index.jsp";

        } else if ("add".equals(action)) {
            String email     = request.getParameter("email");
            String firstName = request.getParameter("firstName");
            String lastName  = request.getParameter("lastName");

            // Model
            User user = new User(firstName, lastName, email);
            request.setAttribute("user", user);

            // (B8-1) current date vào request scope
            request.setAttribute("currentDate", new Date());

            // (B8-1) danh sách User trong session scope
            HttpSession session = request.getSession();
            @SuppressWarnings("unchecked")
            List<User> users = (List<User>) session.getAttribute("users");
            if (users == null) {
                users = new ArrayList<>();
            }
            users.add(user);
            session.setAttribute("users", users);

            url = "/thanks.jsp";
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }
}
