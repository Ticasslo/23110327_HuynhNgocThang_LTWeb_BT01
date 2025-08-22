package baitap;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/loginSession")
public class LoginServletSession extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        resp.sendRedirect("loginsession.html");
    }
    
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Kiểm tra: thang, mk 123
        if (username.equals("thang") && password.equals("123")) {
            out.print("Chào mừng bạn, " + username);

            HttpSession session = request.getSession();
            session.setAttribute("name", username);
            
            out.print("<a href='profileSession'>Vào trang Profile</a><br/>");
            out.print("<a href='logoutSession'>Đăng xuất</a>");
        } else {
            out.print("Tài khoản hoặc mật khẩu không chính xác");
            request.getRequestDispatcher("loginsession.html").include(request, response);
        }
    }
}
