package com.example.studentgroups.servlet;

import com.example.studentgroups.dao.SpecialityDAO;
import com.example.studentgroups.model.Speciality;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/specialities")
public class SpecialityServlet extends HttpServlet {

    private final SpecialityDAO specialityDAO = new SpecialityDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if ("openAdd".equals(req.getParameter("action"))) {
            req.getRequestDispatcher("/add-speciality.jsp").forward(req, resp);
            return;
        }
        if ("edit".equals(req.getParameter("action"))) {
            int id = Integer.parseInt(req.getParameter("id"));
            Speciality speciality = specialityDAO.getById(id);
            req.setAttribute("speciality", speciality);
            req.getRequestDispatcher("/edit-speciality.jsp").forward(req, resp);
            return;
        }

        List<Speciality> list = specialityDAO.getAll();
        req.setAttribute("specialities", list);
        req.getRequestDispatcher("/specialities.jsp").forward(req, resp);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            specialityDAO.delete(id);
            resp.sendRedirect("specialities");
            return;
        }
        if ("update".equals(req.getParameter("action"))) {
            Speciality speciality = new Speciality();
            speciality.setId(Integer.parseInt(req.getParameter("id")));
            speciality.setNameSpeciality(req.getParameter("nameSpeciality"));
            speciality.setProfile(req.getParameter("profile"));
            specialityDAO.update(speciality);
            resp.sendRedirect("specialities");
            return;
        }

        String name = req.getParameter("nameSpeciality");
        String profile = req.getParameter("profile");

        Speciality speciality = new Speciality();
        speciality.setNameSpeciality(name);
        speciality.setProfile(profile);

        specialityDAO.add(speciality);

        resp.sendRedirect("specialities");
    }
}
