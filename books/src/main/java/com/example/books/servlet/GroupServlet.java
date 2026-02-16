package com.example.studentgroups.servlet;

import com.example.studentgroups.dao.SpecialityDAO;
import com.example.studentgroups.dao.QualificationDAO;
import com.example.studentgroups.dao.FormEducationDAO;

import com.example.studentgroups.dao.GroupDAO;
import com.example.studentgroups.model.Group;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/groups")
public class GroupServlet extends HttpServlet {

    private final GroupDAO groupDAO = new GroupDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("openAdd".equals(action)) {
            // Передача списков в форму добавления
            req.setAttribute("specialities", new SpecialityDAO().getAll());
            req.setAttribute("qualifications", new QualificationDAO().getAll());
            req.setAttribute("formeducations", new FormEducationDAO().getAll());

            // Перенаправление на add-group.jsp
            req.getRequestDispatcher("/add-group.jsp").forward(req, resp);
            return;
        }

        // ====== Обычный вывод списка групп ======
        String faculty = req.getParameter("faculty");
        String name = req.getParameter("name");
        String courseStr = req.getParameter("course");

        List<Group> groups;
        if ((faculty != null && !faculty.isEmpty()) ||
                (name != null && !name.isEmpty()) ||
                (courseStr != null && !courseStr.isEmpty())) {

            Integer course = null;
            try {
                course = Integer.parseInt(courseStr);
            } catch (Exception ignored) {}

            groups = groupDAO.searchGroups(faculty, name, course);
        } else {
            groups = groupDAO.getAllGroups();
        }

        req.setAttribute("groups", groups);
        req.setAttribute("specialities", new SpecialityDAO().getAll());
        req.setAttribute("qualifications", new QualificationDAO().getAll());
        req.setAttribute("formeducations", new FormEducationDAO().getAll());

        req.getRequestDispatcher("/groups.jsp").forward(req, resp);
    }



    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            groupDAO.deleteGroup(id);
            resp.sendRedirect("groups");
            return;
        }

        // 👇 Отладочный вывод
        System.out.println("---- FORM DEBUG ----");
        System.out.println("idSpeciality: " + req.getParameter("idSpeciality"));
        System.out.println("idQualification: " + req.getParameter("idQualification"));
        System.out.println("idFormEducation: " + req.getParameter("idFormEducation"));
        System.out.println("faculty: " + req.getParameter("faculty"));
        System.out.println("name: " + req.getParameter("name"));
        System.out.println("course: " + req.getParameter("course"));
        System.out.println("countStudent: " + req.getParameter("countStudent"));
        System.out.println("countSubgroup: " + req.getParameter("countSubgroup"));

        // 💡 Преобразуем и сохраняем
        Group group = new Group();
        group.setIdSpeciality(Integer.parseInt(req.getParameter("idSpeciality")));
        group.setIdQualification(Integer.parseInt(req.getParameter("idQualification")));
        group.setIdFormEducation(Integer.parseInt(req.getParameter("idFormEducation")));
        group.setFaculty(req.getParameter("faculty"));
        group.setName(req.getParameter("name"));
        group.setCourse(Integer.parseInt(req.getParameter("course")));
        group.setCountStudent(Integer.parseInt(req.getParameter("countStudent")));
        group.setCountSubgroup(Integer.parseInt(req.getParameter("countSubgroup")));

        groupDAO.addGroup(group);

        resp.sendRedirect("groups");
    }
}
