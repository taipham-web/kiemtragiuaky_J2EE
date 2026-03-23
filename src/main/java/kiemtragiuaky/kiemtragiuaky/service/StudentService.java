package kiemtragiuaky.kiemtragiuaky.service;

import kiemtragiuaky.kiemtragiuaky.dto.StudentDto;

public interface StudentService {
    void saveStudent(StudentDto studentDto);
    boolean usernameExists(String username);
}
