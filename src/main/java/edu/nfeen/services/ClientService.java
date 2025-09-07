package edu.nfeen.services;

import edu.nfeen.entities.Client;
import edu.nfeen.entities.Profile;
import edu.nfeen.repositories.ClientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client addClient(String name, String email, LocalDate date, String address, String phoneNumber) {
        Profile profile = new Profile(address, phoneNumber);
        return clientRepository.saveClient(name, email, date, profile);
    }
}
