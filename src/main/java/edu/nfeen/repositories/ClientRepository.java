package edu.nfeen.repositories;

import edu.nfeen.entities.Client;
import edu.nfeen.entities.Profile;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public class ClientRepository {

    private final SessionFactory sessionFactory;

    public ClientRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Client saveClient(String name, String email, LocalDate date, Profile profile) {
        Session session = sessionFactory.openSession();
        Client client = new Client(name, email, date, profile);
        session.beginTransaction();
        session.persist(client);
        session.getTransaction().commit();
        session.close();
        return client;
    }
}
