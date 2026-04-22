package com.example.BS.HRMS.service;

import com.example.BS.HRMS.entity.UserProfile;
import com.example.BS.HRMS.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@Transactional  // ✅ transaction fix
public class UserProfileService {

    @Autowired
    private UserProfileRepository repository;

    public UserProfile getOrCreate(String empId) {
        UserProfile profile = repository.findByEmpId(empId);
        if (profile == null) {
            profile = new UserProfile();
            profile.setEmpId(empId);
            profile = repository.save(profile);
        }
        return profile;
    }

    public UserProfile updatePersonal(String empId, Map<String, String> body) {
        UserProfile profile = getOrCreate(empId);

        if (body.containsKey("firstName"))   profile.setFirstName(body.get("firstName"));
        if (body.containsKey("lastName"))    profile.setLastName(body.get("lastName"));
        if (body.containsKey("dob"))         profile.setDob(body.get("dob"));
        if (body.containsKey("designation")) profile.setDesignation(body.get("designation"));
        if (body.containsKey("country"))     profile.setCountry(body.get("country"));
        if (body.containsKey("state"))       profile.setStateVal(body.get("state"));
        if (body.containsKey("city"))        profile.setCity(body.get("city"));
        if (body.containsKey("address"))     profile.setAddress(body.get("address"));

        return repository.save(profile);
    }

    public UserProfile updatePhoto(String empId, String base64Photo) {
        UserProfile profile = getOrCreate(empId);
        profile.setProfilePhoto(base64Photo);
        return repository.save(profile);
    }
}