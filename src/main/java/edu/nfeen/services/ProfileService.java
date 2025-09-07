package edu.nfeen.services;

import edu.nfeen.entities.Client;
import edu.nfeen.entities.Profile;
import edu.nfeen.repositories.ProfileRepository;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Profile createProfile(String address, String phoneNumber) {
        return profileRepository.saveProfile(address, phoneNumber);
    }

}
