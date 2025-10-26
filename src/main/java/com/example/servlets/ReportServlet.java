package com.example.servlets;

import com.example.dao.ProblemDAO;
import com.example.models.Problem;
import com.example.models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ReportServlet extends HttpServlet {

    private ProblemDAO problemDAO = new ProblemDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/report.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        User u = (User) s.getAttribute("user");
        String title = req.getParameter("title");
        String desc = req.getParameter("description");
        String location = req.getParameter("location");

        Problem p = new Problem();
        p.setUserId(u.getId());
        p.setTitle(title);
        p.setDescription(desc);
        p.setLocation(location);
        p.setImagePath(null);
        p.setStatus("Open");

        if (problemDAO.save(p)) {
            resp.sendRedirect(req.getContextPath() + "/");
        } else {
            req.setAttribute("error", "Could not submit report");
            req.getRequestDispatcher("/report.jsp").forward(req, resp);
        }
    }
}
