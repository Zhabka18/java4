package com.example.books.servlet;

import com.example.books.dao.QualificationDAO;
import com.example.books.dao.FormEducationDAO;

import com.example.books.dao.BookDAO;
import com.example.books.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/groups")
public class GroupServlet extends HttpServlet {

    private final BookDAO bookDAO = new BookDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("openAdd".equals(action)) {
            // Передача списков в форму добавления
            req.setAttribute("author", new SpecialityDAO().getAll());
            req.setAttribute("qualifications", new QualificationDAO().getAll());


            // Перенаправление на add-group.jsp
            req.getRequestDispatcher("/add-group.jsp").forward(req, resp);
            return;
        }

        // ====== Обычный вывод списка групп ======
        String faculty = req.getParameter("faculty");
        String name = req.getParameter("name");
        String courseStr = req.getParameter("course");

        List<Book> groups;
        if ((faculty != null && !faculty.isEmpty()) ||
                (name != null && !name.isEmpty()) ||
                (courseStr != null && !courseStr.isEmpty())) {

            Integer course = null;
            try {
                course = Integer.parseInt(courseStr);
            } catch (Exception ignored) {}

            groups = bookDAO.searchBooks(faculty, name, course);
        } else {
            groups = bookDAO.getAllBooks();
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
            bookDAO.deleteGroup(id);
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
        Book group = new Book();
        group.setIdSpeciality(Integer.parseInt(req.getParameter("idSpeciality")));
        group.setIdQualification(Integer.parseInt(req.getParameter("idQualification")));
        group.setIdFormEducation(Integer.parseInt(req.getParameter("idFormEducation")));
        group.setFaculty(req.getParameter("faculty"));
        group.setName(req.getParameter("name"));
        group.setCourse(Integer.parseInt(req.getParameter("course")));
        group.setCountStudent(Integer.parseInt(req.getParameter("countStudent")));
        group.setCountSubgroup(Integer.parseInt(req.getParameter("countSubgroup")));

        bookDAO.addGroup(group);

        resp.sendRedirect("groups");
    }
}
