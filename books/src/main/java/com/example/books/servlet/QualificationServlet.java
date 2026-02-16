package com.example.studentgroups.servlet;

import com.example.studentgroups.dao.QualificationDAO;
import com.example.studentgroups.model.Qualification;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/qualifications")
public class QualificationServlet extends HttpServlet {

    private final QualificationDAO qualificationDAO = new QualificationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            Qualification qualification = new QualificationDAO().getById(id);
            req.setAttribute("qualification", qualification);
            req.getRequestDispatcher("/edit-qualification.jsp").forward(req, resp);
            return;
        }

        if ("add".equals(action)) {
            req.getRequestDispatcher("/add-qualification.jsp").forward(req, resp);
            return;
        }
        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            qualificationDAO.delete(id);
            resp.sendRedirect("qualifications");
            return;
        }
        List<Qualification> list = qualificationDAO.getAll();
        req.setAttribute("qualifications", list);
        req.getRequestDispatcher("/qualifications.jsp").forward(req, resp);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");

        if ("add".equals(action)) {
            String name = req.getParameter("name");
            Qualification q = new Qualification();
            q.setNameQualification(name);
            qualificationDAO.add(q);
            resp.sendRedirect("qualifications");
            return;
        }

        if ("update".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");
            Qualification q = new Qualification();
            q.setId(id);
            q.setNameQualification(name);
            qualificationDAO.update(q);
            resp.sendRedirect("qualifications");
            return;
        }

        // Защита на случай нераспознанного действия
        resp.sendRedirect("qualifications");
    }

}
