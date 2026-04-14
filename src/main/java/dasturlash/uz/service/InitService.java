package dasturlash.uz.service;

import dasturlash.uz.dto.Profile;
import dasturlash.uz.enums.ProfileRole;
import dasturlash.uz.enums.ProfileStatus;
import dasturlash.uz.repository.ProfileRepository;
import dasturlash.uz.util.MD5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InitService {

    @Autowired
    private ProfileRepository profileRepository;

    public void initCreateFile() {
        // Endi txt file yo'q. Ataylab bo'sh qoldirildi.
    }

    public void initAdmin() {
        String login = "adminjon";
        Profile profile = profileRepository.getByLogin(login);

        if (profile == null) {
            Profile admin = new Profile();
            admin.setName("Admin");
            admin.setSurname("Adminov");
            admin.setLogin(login);
            admin.setPassword(MD5Util.encode("12345"));
            admin.setPhone("998911234567");
            admin.setStatus(ProfileStatus.ACTIVE);
            admin.setRole(ProfileRole.ADMIN);
            admin.setCreatedDate(LocalDateTime.now());

            profileRepository.create(admin);
        }
    }

    public void initTestStudent() {
        String login = "testStudent";
        Profile profile = profileRepository.getByLogin(login);

        if (profile == null) {
            Profile student = new Profile();
            student.setName("StudentJon");
            student.setSurname("Studentov");
            student.setLogin(login);
            student.setPassword(MD5Util.encode("12345"));
            student.setPhone("998911234567");
            student.setStatus(ProfileStatus.ACTIVE);
            student.setRole(ProfileRole.STUDENT);
            student.setCreatedDate(LocalDateTime.now());

            profileRepository.create(student);
        }
    }
}