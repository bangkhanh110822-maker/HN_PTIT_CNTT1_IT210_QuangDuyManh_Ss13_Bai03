package com.example.bai03_ss13.repository;

import com.example.bai03_ss13.model.Prescription;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class PrescriptionRepository {

    private final SessionFactory sessionFactory;

    public PrescriptionRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Prescription save(Prescription prescription) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(prescription);
        return prescription;
    }

    public void deleteById(Long id) {
        Session session = sessionFactory.getCurrentSession();
        Prescription prescription = session.get(Prescription.class, id);
        if (prescription != null) {
            session.remove(prescription);
        }
    }
}

