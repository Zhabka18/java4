package com.example.studentgroups.model;

public class Group {
    private int id;
    private int idSpeciality;
    private int idQualification;
    private int idFormEducation;
    private String faculty;
    private String name;
    private int course;
    private int countStudent;
    private int countSubgroup;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdSpeciality() {
        return idSpeciality;
    }

    public void setIdSpeciality(int idSpeciality) {
        this.idSpeciality = idSpeciality;
    }

    public int getIdQualification() {
        return idQualification;
    }

    public void setIdQualification(int idQualification) {
        this.idQualification = idQualification;
    }

    public int getIdFormEducation() {
        return idFormEducation;
    }

    public void setIdFormEducation(int idFormEducation) {
        this.idFormEducation = idFormEducation;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public int getCountStudent() {
        return countStudent;
    }

    public void setCountStudent(int countStudent) {
        this.countStudent = countStudent;
    }

    public int getCountSubgroup() {
        return countSubgroup;
    }

    public void setCountSubgroup(int countSubgroup) {
        this.countSubgroup = countSubgroup;
    }
}
