package by.rozze.web2.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/controller")
public class ControllerServlet extends HttpServlet {
    private static final String ERROR_MESSAGE = "Произошла ошибка при обработке запроса";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            if (pointCheckRequest(req)) {
                resp.sendRedirect("./areaCheck?" + req.getQueryString());
                return;
            }
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
        } catch (ServletException e) {
            req.setAttribute("errorMessage", ERROR_MESSAGE);
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
        }
    }

    private boolean pointCheckRequest(HttpServletRequest req) throws ServletException {
        String x = req.getParameter("x");
        String y = req.getParameter("y");
        String r = req.getParameter("r");

        return x != null && !x.trim().isEmpty() &&
                y != null && !y.trim().isEmpty() &&
                r != null && !r.trim().isEmpty();
    }
}
