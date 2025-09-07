package edu.nfeen.repositories;

import edu.nfeen.entities.Client;
import edu.nfeen.entities.Profile;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class ProfileRepository {

    private final SessionFactory sessionFactory;

    public ProfileRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Profile saveProfile(String address, String phoneNumber) {
        Session session = sessionFactory.openSession();
        Profile profile = new Profile(address, phoneNumber);
        session.beginTransaction();
        session.persist(profile);
        session.getTransaction().commit();
        session.close();
        return profile;
    }
}
