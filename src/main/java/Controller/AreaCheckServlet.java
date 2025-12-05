package Controller;

import Model.DataContainers.Point;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static Model.HitHandler.inArea;
import static Model.Validator.isValid;

@WebServlet("/checkArea")
public class AreaCheckServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        ServletContext servletContext = getServletContext();

        String x = request.getParameter("x");
        String y = request.getParameter("y");
        String r = request.getParameter("r");

        servletContext.setAttribute("x", x);
        servletContext.setAttribute("y", y);
        servletContext.setAttribute("r", r);

        if (!isValid(x, y, r)) {
            request.setAttribute("result", "Данные вне диапазона!");
            RequestDispatcher requestDispatcher = servletContext.getRequestDispatcher("/view/result.jsp");
            requestDispatcher.forward(request, response);
        } else {
            double numX = Double.parseDouble(x);
            double numY = Double.parseDouble(y);
            double numR = Double.parseDouble(r);

            ServletContext context = getServletContext();
            List<Point> points = (List<Point>) context.getAttribute("points");

            if (points == null) {
                points = new ArrayList<Point>();
            }

            if (inArea(numX, numY, numR)) {
                request.setAttribute("result", "Попадание");
                points.add(new Point(points.size(), numX, numY, numR, true));
            } else {
                request.setAttribute("result", "Промах");
                points.add(new Point(points.size(), numX, numY, numR, false));
            }
            context.setAttribute("points", points);
            RequestDispatcher requestDispatcher = servletContext.getRequestDispatcher("/view/result.jsp");
            requestDispatcher.forward(request, response);
        }
    }
}
