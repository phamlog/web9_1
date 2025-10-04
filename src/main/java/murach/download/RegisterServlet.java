package murach.download;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet; // có thể dùng annotation hoặc web.xml; dùng cả 2 cũng không sao
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Nếu truy cập /register bằng GET -> mở form
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String heardFrom = request.getParameter("heardFrom");
        String updates = request.getParameter("updates"); // checkbox: null hoặc "true"
        String contactVia = request.getParameter("contactVia");

        // Lưu vài cookie để index.jsp có thể chào mừng
        addCookie("firstName", firstName, request, response);
        addCookie("email", email, request, response);

        // Có thể lưu thêm nếu bạn muốn xem trong view_cookies.jsp
        addCookie("lastName", lastName, request, response);
        addCookie("heardFrom", heardFrom, request, response);
        addCookie("updates", (updates != null) ? "Yes" : "No", request, response);
        addCookie("contactVia", contactVia, request, response);

        // Quay lại trang chủ để hiển thị "Welcome back, <firstName>!"
        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }

    private void addCookie(String name, String value, HttpServletRequest req, HttpServletResponse resp) {
        if (value == null) value = "";
        Cookie c = new Cookie(name, value);
        c.setPath(req.getContextPath().isEmpty() ? "/" : req.getContextPath());
        c.setMaxAge(60 * 60 * 24 * 365); // 1 năm
        resp.addCookie(c);
    }
}