package Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/processReq")
public class ControllerServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        response.setContentType("text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        request.setCharacterEncoding("UTF-8");

        ServletContext servletContext = getServletContext();
        String path = "";

        String x = request.getParameter("x");
        String y = request.getParameter("y");
        String r = request.getParameter("r");

        if (r == null) {
            r = "5";
        }
        request.setAttribute("r", r);

        if (x != null && y != null && r != null) {
            path = "/checkArea";
        } else {
            request.setAttribute("result", "Не валидные данные!");
            path = "/view/result.jsp";
        }
        RequestDispatcher requestDispatcher = servletContext.getRequestDispatcher(path);
        requestDispatcher.forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        ServletContext servletContext = getServletContext();

        String r = request.getParameter("r");
        if (r == null) {
            r = "5";
        }
        request.setAttribute("r", r);

        RequestDispatcher requestDispatcher = servletContext.getRequestDispatcher("/view/index.jsp");
        requestDispatcher.forward(request, response);
    }
}
