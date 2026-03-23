package kiemtragiuaky.kiemtragiuaky.service.impl;

import kiemtragiuaky.kiemtragiuaky.dto.StudentDto;
import kiemtragiuaky.kiemtragiuaky.entity.Role;
import kiemtragiuaky.kiemtragiuaky.entity.Student;
import kiemtragiuaky.kiemtragiuaky.repository.RoleRepository;
import kiemtragiuaky.kiemtragiuaky.repository.StudentRepository;
import kiemtragiuaky.kiemtragiuaky.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void saveStudent(StudentDto studentDto) {
        Student student = new Student();
        student.setUsername(studentDto.getUsername());
        student.setEmail(studentDto.getEmail());
        student.setPassword(passwordEncoder.encode(studentDto.getPassword()));

        Role role = roleRepository.findByName("STUDENT");
        if (role == null) {
            role = new Role();
            role.setName("STUDENT");
            role = roleRepository.save(role);
        }

        Set<Role> roles = new HashSet<>();
        roles.add(role);
        student.setRoles(roles);

        studentRepository.save(student);
    }

    @Override
    public boolean usernameExists(String username) {
        return studentRepository.findByUsername(username) != null;
    }
}
