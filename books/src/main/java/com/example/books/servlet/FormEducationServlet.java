package com.example.studentgroups.servlet;

import com.example.studentgroups.dao.FormEducationDAO;
import com.example.studentgroups.model.FormEducation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/forms")
public class FormEducationServlet extends HttpServlet {

    private final FormEducationDAO dao = new FormEducationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        String id = req.getParameter("id");

        if ("delete".equals(action)) {
            dao.delete(Integer.parseInt(id));
            resp.sendRedirect("forms");
            return;
        }

        if ("edit".equals(action)) {
            FormEducation form = dao.getById(Integer.parseInt(id));
            req.setAttribute("formeducation", form);
            req.getRequestDispatcher("edit-formeducation.jsp").forward(req, resp);
            return;
        }

        if ("add".equals(action)) {
            req.getRequestDispatcher("add-formeducation.jsp").forward(req, resp);
            return;
        }

        List<FormEducation> list = dao.getAll();
        req.setAttribute("formeducations", list);
        req.getRequestDispatcher("formeducations.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String id = req.getParameter("id");
        String nameForm = req.getParameter("nameForm");

        if (id != null && !id.isEmpty()) {
            FormEducation form = new FormEducation();
            form.setId(Integer.parseInt(id));
            form.setNameForm(nameForm);
            dao.update(form);
        } else {
            FormEducation form = new FormEducation();
            form.setNameForm(nameForm);
            dao.add(form);
        }

        resp.sendRedirect("forms");
    }
}
