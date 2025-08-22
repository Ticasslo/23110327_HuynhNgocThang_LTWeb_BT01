package baitap;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns= {"/login"})
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        resp.sendRedirect("login.html");
    }

  
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        resp.setContentType("text/html");

        // lấy dữ liệu từ tham số của form
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        //thang , mk: 123
        if(user.equals("thang") && pass.equals("123")) {
            Cookie cookie = new Cookie("username", user); // khởi tạo cookie
            cookie.setMaxAge(30); // cookie tồn tại 30s
            resp.addCookie(cookie);

            // chuyển sang trang HelloServlet
            resp.sendRedirect(req.getContextPath() + "/hello");
        } else {
            // đăng nhập sai quay lại LoginServlet
        	resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}
