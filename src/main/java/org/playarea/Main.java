package org.playarea;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Student s = new Student();
        s.setSid(12);
        s.setName("Brungi");
        s.setMarks(99);

//        Configuration configuration = new Configuration();
//        configuration.addAnnotatedClass(Student.class);
//        configuration.configure("hibernate.cfg.xml");
//        SessionFactory sessionFactory = configuration.buildSessionFactory();

        //The above lines can be written as below as well, in one line
        SessionFactory sessionFactory = new Configuration()
                .addAnnotatedClass(Student.class)
                .configure()
                .buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(s);
        transaction.commit();

        //Fetching the data that is persisted. Note get() is deprecated but not removed.
        Student s2 = session.get(Student.class,12);
        session.close();
        sessionFactory.close();
        System.out.println(s2);
    }
}