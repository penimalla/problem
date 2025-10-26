package com.example.servlets;

import com.example.dao.ProblemDAO;
import com.example.models.Problem;
import com.example.models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class AdminServlet extends HttpServlet {

    private ProblemDAO problemDAO = new ProblemDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        User u = (User) s.getAttribute("user");
        if (!u.isAdmin()) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        if ("list".equals(action)) {
            List<Problem> list = problemDAO.findAll();
            req.setAttribute("problems", list);
            req.getRequestDispatcher("/admin.jsp").forward(req, resp);
            return;
        } else if ("update".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            String status = req.getParameter("status");
            problemDAO.updateStatus(id, status);
            resp.sendRedirect(req.getContextPath() + "/admin?action=list");
            return;
        }

        resp.sendRedirect(req.getContextPath() + "/admin?action=list");
    }
}
