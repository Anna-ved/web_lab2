package by.rozze.web2.controller;

import by.rozze.web2.model.Point;
import by.rozze.web2.mail.MailService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@WebServlet("/areaCheck")
public class AreaCheckServlet extends HttpServlet {
    private static final Set<Double> VALID_X_VALUES = Set.of(-5.0, -4.0, -3.0, -2.0, -1.0, 0.0, 1.0, 2.0, 3.0);
    private static final Set<Double> VALID_R_VALUES = Set.of(1.0, 1.5, 2.0, 2.5, 3.0);
    private static final String ERR0R_MESSAGE = "Вы вводите невалидные данные";
    private static final int EMAIL_THRESHOLD = 10;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        long startTime = System.nanoTime();
        try {
            if (req.getParameter("x") == null ||
                    req.getParameter("y") == null ||
                    req.getParameter("r") == null) {

                req.setAttribute("errorMessage", ERR0R_MESSAGE);
                req.getRequestDispatcher("/error.jsp").forward(req, resp);
                return;
            }
            double x = Double.parseDouble(req.getParameter("x"));
            double y = Double.parseDouble(req.getParameter("y"));
            double r = Double.parseDouble(req.getParameter("r"));

            if (!isValidX(x) || !isValidY(y) || !isValidR(r)) {
                req.setAttribute("errorMessage", ERR0R_MESSAGE);
                req.getRequestDispatcher("/error.jsp").forward(req, resp);
                return;
            }

            boolean isHit = checkHit(x, y, r);
            String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            long endTime = System.nanoTime();
            double workTime = (endTime - startTime) / 1000000.0;
            Point point = new Point(x, y, r, isHit, currentTime, workTime);


            HttpSession session = req.getSession();
            @SuppressWarnings("unchecked") List<Point> results = (List<Point>) session.getAttribute("results");
            if (results == null) {
                results = new ArrayList<>();
            }
            session.setAttribute("lastPoint", point);
            results.add(point);
            session.setAttribute("results", results);

            if (results.size() % EMAIL_THRESHOLD == 0) {
                List<Point> lastTenPoints = getLastTenPoints(results);
                new Thread(() -> {
                    MailService.sendStatistics(lastTenPoints);
                }).start();
            }

            resp.sendRedirect(req.getContextPath() + "/table.jsp");

        }  catch (NumberFormatException e) {
            req.setAttribute("errorMessage", ERR0R_MESSAGE);
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
        }
    }

    private List<Point> getLastTenPoints(List<Point> allPoints) {
        int startIndex = Math.max(0, allPoints.size() - EMAIL_THRESHOLD);
        return new ArrayList<>(allPoints.subList(startIndex, allPoints.size()));
    }

    private boolean isValidR(double r) {
        return VALID_R_VALUES.contains(r);
    }

    private boolean isValidY(double y) {
        return y >= -3 && y <= 3;
    }

    private boolean isValidX(double x) {
        return VALID_X_VALUES.contains(x);
    }

    public static boolean checkHit(double x, double y, double r) {
        return isRect(x, y, r) || isTriangle(x, y, r) || isCircle(x, y, r);
    }

    private static boolean isTriangle(double x, double y, double r) {
        return x <= 0.0 && x >= -r && y <= 0.0 && y >= -r && (y >= -x - r);
    }

    private static boolean isRect(double x, double y, double r) {
        return x >= 0.0 && y <= 0.0 && x <= r && y >= -r;
    }

    private static boolean isCircle(double x, double y, double r) {
        return x <= 0.0 && y >= 0.0 && x * x + y * y <= r / 2.0 * r / 2.0;
    }
}
