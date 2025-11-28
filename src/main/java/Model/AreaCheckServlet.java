package Model;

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

        request.setAttribute("x", x);
        request.setAttribute("y", y);
        request.setAttribute("r", r);

        if (!isValid(x, y, r)) {
            request.setAttribute("result", "Данные вне диапазона!");
            RequestDispatcher requestDispatcher = servletContext.getRequestDispatcher("/view/result.jsp");
            requestDispatcher.forward(request, response);
            return;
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

//    private void sendResponse(HttpServletRequest request, HttpServletResponse response) throws IOException {
//        ObjectMapper mapper = new ObjectMapper();
//        mapper.findAndRegisterModules();
//        Response resp = formResponseObject(request);
//        response.setContentType("application/json");
//        PrintWriter out = response.getWriter();
//        try (StringWriter writer = new StringWriter()){
//            mapper.writeValue(writer, resp);
//            String result = writer.toString();
//            out.println(result);
//        } catch (IOException ignore) {}
//    }
//
//    private Response formResponseObject(HttpServletRequest request) {
//        Response response = new Response();
//        response.valid = (boolean) request.getAttribute("valid");
//        response.inArea = (boolean) request.getAttribute("inArea");
//        return response;
//    }

    private boolean isValid(String x, String y, String r) {
        try {
            double numX = Double.parseDouble(x);
            double numY = Double.parseDouble(y);
            double numR = Double.parseDouble(r);

            return numR > 0;
        } catch (NullPointerException | NumberFormatException e) {
            return false;
        }
    }

    private boolean inArea(double x, double y, double r) {
        if (x >= 0 && y >= 0) {
            return false;
        } else if (x >= 0 && y < 0) {
            return y >= x / 2 - r / 2;
        } else if (x < 0 && y >= 0) {
            return (-x <= r / 2) && (y <= r);
        } else if (x < 0 && y < 0) {
            return (x * x + y * y <= r * r);
        }
        return false;
    }
}
