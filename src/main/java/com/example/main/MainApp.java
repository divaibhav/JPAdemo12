package com.example.main;

import com.example.entity.Grade;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class MainApp {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("studentPU");

        EntityManager em = emf.createEntityManager();

  /*      //defining object for each table
        Student s1 = new Student();
        s1.setName("Ramesh Sharma");
        s1.setEmail("ramesh@gmail.com");

        Student s2 = new Student();
        s2.setName("Suresh Kumar");
        s2.setEmail("suresh@gmail.com");

        Subject math = new Subject();
        math.setName("Maths");

        Subject english = new Subject();
        english.setName("English");

        Grade g1 = new Grade();
        g1.setStudent(s1);
        g1.setSubject(math);
        g1.setGrade("B");

        Grade g2 = new Grade();
        g2.setStudent(s1);
        g2.setSubject(english);
        g2.setGrade("A+");

        Grade g3 = new Grade();
        g3.setStudent(s2);
        g3.setSubject(math);
        g3.setGrade("A");

        Grade g4 = new Grade();
        g4.setStudent(s2);
        g4.setSubject(english);
        g4.setGrade("A+");


        //now to save object into database

        //we need to save data using transaction
        em.getTransaction().begin();
        // we will save all the objects, by using persist method of entity manager

        em.persist(s1);
        em.persist(s2);

        em.persist(math);
        em.persist(english);

        em.persist(g1);
        em.persist(g2);
        em.persist(g3);
        em.persist(g4);

        em.getTransaction().commit();*/

        em.getTransaction().begin();
        // get a grade from grade table
        Grade grade = em.find(Grade.class, 10);

        em.getTransaction().commit();
        System.out.println("grade = " + grade);
        if (grade != null) {
            System.out.println("grade.getStudent().getId() = " + grade.getStudent().getId());
            System.out.println("grade.getSubject().getId() = " + grade.getSubject().getId());
            System.out.println("grade.getId() = " + grade.getId());
            System.out.println("grade.getGrade() = " + grade.getGrade());
        } else {
            System.out.println("Invalid grade id");
        }
        emf.close();
    }
}
