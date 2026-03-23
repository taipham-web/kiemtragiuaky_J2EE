package kiemtragiuaky.kiemtragiuaky.security;

import kiemtragiuaky.kiemtragiuaky.entity.Role;
import kiemtragiuaky.kiemtragiuaky.entity.Student;
import kiemtragiuaky.kiemtragiuaky.repository.RoleRepository;
import kiemtragiuaky.kiemtragiuaky.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);
        Map<String, Object> attributes = oAuth2User.getAttributes();

        String email = (String) attributes.get("email");
        String username = email;

        Student student = studentRepository.findByUsername(username);

        if (student == null) {
            student = new Student();
            student.setUsername(username);
            student.setEmail(email);
            student.setPassword(passwordEncoder.encode("OAUTH2_PWPWD_" + System.currentTimeMillis()));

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

        Set<GrantedAuthority> authorities = student.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                .collect(Collectors.toSet());

        return new DefaultOAuth2User(authorities, attributes, "email");
    }
}
