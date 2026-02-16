package com.example.studentgroups.servlet;

import com.example.studentgroups.dao.*;
import com.example.studentgroups.model.Group;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/edit-group")
public class GroupEditServlet extends HttpServlet {

    private final GroupDAO groupDAO = new GroupDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        Group group = groupDAO.getGroupById(id);

        req.setAttribute("group", group);
        req.setAttribute("specialities", new SpecialityDAO().getAll());
        req.setAttribute("qualifications", new QualificationDAO().getAll());
        req.setAttribute("formeducations", new FormEducationDAO().getAll());

        req.getRequestDispatcher("/edit-group.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        Group group = new Group();
        group.setId(Integer.parseInt(req.getParameter("id")));
        group.setIdSpeciality(Integer.parseInt(req.getParameter("idSpeciality")));
        group.setIdQualification(Integer.parseInt(req.getParameter("idQualification")));
        group.setIdFormEducation(Integer.parseInt(req.getParameter("idFormEducation")));
        group.setFaculty(req.getParameter("faculty"));
        group.setName(req.getParameter("name"));
        group.setCourse(Integer.parseInt(req.getParameter("course")));
        group.setCountStudent(Integer.parseInt(req.getParameter("countStudent")));
        group.setCountSubgroup(Integer.parseInt(req.getParameter("countSubgroup")));

        groupDAO.updateGroup(group);

        resp.sendRedirect("groups");
    }
}
